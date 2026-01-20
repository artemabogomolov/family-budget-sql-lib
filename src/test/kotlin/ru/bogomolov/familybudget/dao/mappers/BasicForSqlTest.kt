package ru.bogomolov.familybudget.dao.mappers

import java.util.Objects
import liquibase.Liquibase
import liquibase.database.core.H2Database
import liquibase.database.jvm.JdbcConnection
import liquibase.resource.ClassLoaderResourceAccessor
import org.apache.ibatis.exceptions.PersistenceException
import org.apache.ibatis.io.Resources
import org.apache.ibatis.session.SqlSession
import org.apache.ibatis.session.SqlSessionFactoryBuilder
import org.instancio.Instancio
import org.instancio.InstancioClassApi
import org.instancio.Select.field
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.AfterAllCallback
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.extension.ExtensionContext
import org.opentest4j.AssertionFailedError
import ru.bogomolov.familybudget.dao.mappers.base.AbstractBusinessMapper
import ru.bogomolov.familybudget.dao.mappers.base.AbstractDomainMapper
import ru.bogomolov.familybudget.dao.model.AbstractBusinessDomain
import ru.bogomolov.familybudget.dao.model.AbstractDomain

/**
 * Путь к конфигурации mybatis для тестирования набора мапперов для работы со справочниками.
 */
const val MYBATIS_CONFIG: String =
  "mybatis/config/mybatis-config.xml"

/**
 * Путь к файлу, который содержит changeSet для раскатывания базы в промышленной эксплуатации.
 */
const val SQL_CHANGELOG_FILE = "sql/schema/db-changelog-master.xml"

/**
 * Имя настройки для конфигурации автотестирования. Жёстко дефолтную конфигурацию мы не задаём.
 */
const val MYBATIS_AUTOTEST_ENVIRONMENT_NAME = "MYBATIS_ENVIRONMENT"

/**
 * Абстрактный класс, который должны наследовать все тесты мапперов.
 */
@ExtendWith(AbstractMapperTest.SqlSessionFactoryExtension::class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
abstract class AbstractMapperTest<T : AbstractDomain, M : AbstractDomainMapper<T>>(
  configName: String,
  mapperClazz: Class<M>,
  private val entityClazz: Class<T>,
) {
  /**
   * Используемый для тестирования маппер.
   */
  protected val mapper: M
  private val sqlSession: SqlSession
  private val liquibase: Liquibase

  init {
    val reader = Resources.getResourceAsReader(configName)
    reader.use {
      val autotestEnvironmentName = System.getProperty(MYBATIS_AUTOTEST_ENVIRONMENT_NAME)
      val sqlSessionFactory =
        SqlSessionFactoryBuilder()
          .build(
            it,
            autotestEnvironmentName,
          )
      sqlSession = sqlSessionFactory.openSession()
      println("для класса ${this.javaClass.name} успешно открыта sql сессия c окружением $autotestEnvironmentName из файла конфигурации $configName")
      mapper = sqlSession.getMapper<M>(mapperClazz)
      val db = H2Database()
      db.connection = JdbcConnection(sqlSession.connection)

      liquibase =
        Liquibase(
          SQL_CHANGELOG_FILE,
          ClassLoaderResourceAccessor(),
          db,
        )
      liquibase.update()
      println("для класса ${this.javaClass.name} успешно получен маппер ${mapperClazz.name} из файла конфигурации $configName")
    }
  }

  /**
   * Создаёт экземпляр класса модели для того чтобы дальше можно было заполнять поля, если требуется.
   */
  protected fun getInstancioForEntityClass(): InstancioClassApi<T> = Instancio.of(entityClazz)

  /**
   * Расширение, закрывающее сессию с БД по окончании тестирования.
   */
  class SqlSessionFactoryExtension : AfterAllCallback {
    /**
     *
     */
    override fun afterAll(context: ExtensionContext) {
      if (context.testInstance.isEmpty) {
        throw ExceptionInInitializerError(" ${context.testInstance} не поддерживается для тестов мапперов!")
      }
      val value = context.testInstance.get()
      if (value !is AbstractMapperTest<*, *>) {
        throw ExceptionInInitializerError(" ${value.javaClass.name} не поддерживается для тестов мапперов!")
      }
      if (!value.liquibase.database.connection.isClosed) {
        value.sqlSession.close()
        value.liquibase.database.connection
          .close()
      }
      println("Sql сессия для класса ${value.javaClass.name} закрыта успешно!")
    }
  }
}

/**
 * Базовый класс теста для мапперов, содержащих бизнес-логику.
 * Проверка на CRUD операции.
 */
abstract class AbstractLogicMapperTest<T : AbstractBusinessDomain, M : AbstractBusinessMapper<T>>(
  configName: String,
  mapperClazz: Class<M>,
  entityClazz: Class<T>,
) : AbstractMapperTest<
    T,
    M,
  >(
    configName,
    mapperClazz,
    entityClazz,
  ) {
  /**
   * Задаёт сущность для вставки в БД.
   * По умолчанию просто случайными значениями согласно типу поля.
   * Исключением является поле id.
   */
  protected open fun getEntityValue(ignores: List<String> = listOf("id")): T {
    val result = getInstancioForEntityClass()
    ignores
      .stream()
      .filter { name -> Objects.nonNull(name) }
      .forEach { name -> result.ignore(field(name)) }
    return result.create()
  }

  /**
   * Задаёт сущность для вставки в БД.
   * По умолчанию просто случайными значениями согласно типу поля.
   * Исключением является поле id.
   * Поле id передаётся отдельно(технически должно быть равно сущности, которая обновляется).
   */
  protected open fun getEntityValueForUpdate(
    ignores: List<String> = listOf(),
    id: Long,
  ): T {
    val result = getInstancioForEntityClass()
    ignores
      .stream()
      .filter { name -> Objects.nonNull(name) }
      .forEach { name -> result.ignore(field(name)) }
    assertNotNull(
      id,
      "id не может быть пустым при обновлении сущности!",
    )
    result.set(
      field("id"),
      id,
    )
    return result.create()
  }

  @Test
  internal fun shouldInsertAndGetEntity() {
    val exceptedEntity = getEntityValue()
    val rowsCount = mapper.insert(exceptedEntity)
    Assertions.assertEquals(
      1L,
      rowsCount,
    )
    val exceptedEntityId = exceptedEntity.id!!
    val actualEntity = mapper.findById(exceptedEntityId)
    try {
      Assertions.assertEquals(
        exceptedEntity,
        actualEntity,
      )
    } finally {
      mapper.deleteById(exceptedEntityId)
    }
    Assertions.assertNull(mapper.findById(exceptedEntityId))
  }

  @Test
  internal fun shouldUpdateAndGetEntity() {
    val exceptedEntity = getEntityValue()
    mapper.insert(exceptedEntity)
    val insertedEntityId = exceptedEntity.id!!
    val insertedEntity = mapper.findById(insertedEntityId)
    try {
      Assertions.assertEquals(
        exceptedEntity,
        insertedEntity,
      )
    } catch (e: AssertionFailedError) {
      mapper.deleteById(insertedEntityId)
      throw AssertionFailedError(
        e.message,
        e,
      )
    }
    val updatingEntity = getEntityValueForUpdate(id = insertedEntityId)
    mapper.update(updatingEntity)
    val updatedEntity = mapper.findById(insertedEntityId)
    Assertions.assertNotEquals(
      insertedEntity,
      updatedEntity,
    )
    Assertions.assertNotEquals(
      exceptedEntity,
      updatedEntity,
    )
    Assertions.assertEquals(
      updatingEntity,
      updatedEntity,
    )
    mapper.deleteById(insertedEntityId)
    Assertions.assertNull(mapper.findById(insertedEntityId))
  }

  @Test
  internal fun shouldInsertAndDeleteEntity() {
    val exceptedEntity = getEntityValue()
    mapper.insert(exceptedEntity)
    val insertedEntityId = exceptedEntity.id!!
    val insertedEntity = mapper.findById(insertedEntityId)
    try {
      Assertions.assertEquals(
        exceptedEntity,
        insertedEntity,
      )
    } catch (e: AssertionFailedError) {
      mapper.deleteById(insertedEntityId)
      throw AssertionFailedError(
        e.message,
        e,
      )
    }
    val updatingEntity = getEntityValueForUpdate(id = insertedEntityId)
    mapper.update(updatingEntity)
    val updatedEntity = mapper.findById(insertedEntityId)
    Assertions.assertNotEquals(
      insertedEntity,
      updatedEntity,
    )
    Assertions.assertNotEquals(
      exceptedEntity,
      updatedEntity,
    )
    Assertions.assertEquals(
      updatingEntity,
      updatedEntity,
    )
    mapper.deleteById(insertedEntityId)
    Assertions.assertNull(mapper.findById(insertedEntityId))
  }

  /**
   * Список сущностей, в которых содержатся ошибки в данных.
   */
  protected open fun getEntityValuesWithDataError(): List<T> = listOf()

  @Test
  internal fun shouldDontInsertBecauseHasErrorInData() {
    val list = getEntityValuesWithDataError()
    for (item in list) {
      assertThrows<PersistenceException> { mapper.insert(item) }
    }
  }
}