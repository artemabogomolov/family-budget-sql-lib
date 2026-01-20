package ru.bogomolov.familybudget.dao.mappers.base

import org.apache.ibatis.annotations.Param
import ru.bogomolov.familybudget.dao.model.AbstractBusinessDomain
import ru.bogomolov.familybudget.dao.model.AbstractDomain

/**
 * Базовый класс для всех типов мапперов.
 * @property T класс сущности, расширяющий ru.bogomolov.familybudget.dao.model.AbstractDomain
 */
interface AbstractDomainMapper<T : AbstractDomain>

/**
 * Базовый класс для всех типов мапперов, связанных с бизнес-логикой.
 * @property T класс сущности, расширяющий **ru.bogomolov.familybudget.dao.model.AbstractDomain**
 */
interface AbstractBusinessMapper<T : AbstractBusinessDomain> : AbstractDomainMapper<T> {
  /**
   * Вставка данных сущности в БД.
   * @param entity данные сущности.
   * @return идентификатор записи в БД, в случае успеха.
   *
   */
  fun insert(entity: T): Long

  /**
   * Обновляет данные сущности в БД.
   * @param entity данные сущности.
   * @return true, если обновление успешно.
   */
  fun update(entity: T): Long

  /**
   * Удаляет данные сущности из БД по id сущности.
   * @param id идентификатор сущности.
   * @return true, если удаление успешно.
   */
  fun deleteById(
    @Param("id") id: Long,
  ): Long

  /**
   * Производит поиск сущности по идентификатору.
   * @param id идентификатор сущности.
   * @return возвращает данные сущности.
   */
  fun findById(
    @Param("id") id: Long,
  ): T
}