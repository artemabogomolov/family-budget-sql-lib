package ru.bogomolov.familybudget.dao.mappers

import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import ru.bogomolov.familybudget.dao.mappers.domain.CurrencyDictionaryItemMapper
import ru.bogomolov.familybudget.dao.mappers.domain.OKOFDictionaryItemMapper
import ru.bogomolov.familybudget.dao.mappers.domain.OKSMDictionaryItemMapper
import ru.bogomolov.familybudget.dao.model.CurrencyDictionaryItem
import ru.bogomolov.familybudget.dao.model.OKOFDictionaryItem
import ru.bogomolov.familybudget.dao.model.OKSMDictionaryItem

private const val CURRENCY_VALUE = 643L
private const val COUNTRY_CODE = 643L
private const val CREATOR = 1L
private val createdTime: LocalDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS)

internal class CurrencyDictionaryItemMapperTest :
  AbstractLogicMapperTest<CurrencyDictionaryItem, CurrencyDictionaryItemMapper>(
    MYBATIS_CONFIG,
    CurrencyDictionaryItemMapper::class.java,
    CurrencyDictionaryItem::class.java,
  ) {
  @Test
  fun shouldInsertWithDescription() {
    val exceptedEntity =
      CurrencyDictionaryItem(
        id = null,
        createdBy = CREATOR,
        createdAt = createdTime,
        lastUpdatedBy = CREATOR,
        lastUpdatedAt = createdTime,
        isoCode = CURRENCY_VALUE,
        isoName = "RUR",
        rusName = "Рубль",
        engName = "",
        description = null,
      )
    Assertions.assertEquals(1L, mapper.insert(exceptedEntity))
    val exceptedEntityId = exceptedEntity.id!!
    val actualEntity = mapper.findById(exceptedEntityId)
    try {
      Assertions.assertEquals(exceptedEntity, actualEntity)
    } finally {
      mapper.deleteById(exceptedEntityId)
    }
  }

  override fun getEntityValue(ignores: List<String>): CurrencyDictionaryItem =
    CurrencyDictionaryItem(
      id = null,
      createdBy = CREATOR,
      createdAt = createdTime,
      lastUpdatedBy = CREATOR,
      lastUpdatedAt = createdTime,
      isoCode = CURRENCY_VALUE,
      isoName = "RUR",
      rusName = "Рубль",
      engName = "Ruble",
      description = null,
    )

  override fun getEntityValueForUpdate(
    ignores: List<String>,
    id: Long,
  ): CurrencyDictionaryItem =
    CurrencyDictionaryItem(
      id = id,
      createdBy = CREATOR,
      createdAt = createdTime,
      lastUpdatedBy = CREATOR,
      lastUpdatedAt = createdTime,
      isoCode = CURRENCY_VALUE,
      isoName = "RUB",
      rusName = "Рубль",
      engName = "Ruble",
      description = "Изменено описание + трехбуквенный код валюты",
    )

  override fun getEntityValuesWithDataError(): List<CurrencyDictionaryItem> =
    listOf(
      super.getEntityValue(listOf("id", "createdBy", "lastUpdatedBy")),
    )
}

internal class OKOFDictionaryItemMapperTest :
  AbstractLogicMapperTest<OKOFDictionaryItem, OKOFDictionaryItemMapper>(
    MYBATIS_CONFIG,
    OKOFDictionaryItemMapper::class.java,
    OKOFDictionaryItem::class.java,
  ) {
  override fun getEntityValue(ignores: List<String>): OKOFDictionaryItem =
    OKOFDictionaryItem(
      id = null,
      createdBy = CREATOR,
      createdAt = createdTime,
      lastUpdatedBy = CREATOR,
      lastUpdatedAt = createdTime,
      code = "100.00.00",
      name = "Здания",
      autokey = "100.00.00-autokey",
      description = null,
    )

  override fun getEntityValueForUpdate(
    ignores: List<String>,
    id: Long,
  ): OKOFDictionaryItem =
    OKOFDictionaryItem(
      id = id,
      createdBy = CREATOR,
      createdAt = createdTime,
      lastUpdatedBy = CREATOR,
      lastUpdatedAt = createdTime,
      code = "100.00.01",
      name = "Сооружения",
      autokey = "100.00.01-autokey",
      description = "Описание записи ОКОФ",
    )

  /*override fun getEntityValuesWithDataError(): List<OKOFDictionaryItem> = listOf(
      super.getEntityValue(listOf("id", "createdAt", "lastUpdatedAt", "description")),
      super.getEntityValue(listOf("id", "createdBy", "lastUpdatedBy"))
  )*/
}

internal class OKSMDictionaryItemMapperTest :
  AbstractLogicMapperTest<OKSMDictionaryItem, OKSMDictionaryItemMapper>(
    MYBATIS_CONFIG,
    OKSMDictionaryItemMapper::class.java,
    OKSMDictionaryItem::class.java,
  ) {
  override fun getEntityValue(ignores: List<String>): OKSMDictionaryItem =
    OKSMDictionaryItem(
      id = null,
      createdBy = CREATOR,
      createdAt = createdTime,
      lastUpdatedBy = CREATOR,
      lastUpdatedAt = createdTime,
      code = COUNTRY_CODE,
      fullName = "Российская федерация",
      shortName = "РФ",
      alpha2Code = "RU",
      alpha3Code = "RUS",
      autokey = "643-autokey",
    )

  override fun getEntityValueForUpdate(
    ignores: List<String>,
    id: Long,
  ): OKSMDictionaryItem =
    OKSMDictionaryItem(
      id = id,
      createdBy = CREATOR,
      createdAt = createdTime,
      lastUpdatedBy = CREATOR,
      lastUpdatedAt = createdTime,
      code = COUNTRY_CODE,
      fullName = "Российская федерация",
      shortName = "Россия",
      alpha2Code = "RU",
      alpha3Code = "RUS",
      autokey = "643-autokey",
    )

  /* override fun getEntityValuesWithDataError(): List<OKSMDictionaryItem> = listOf<OKSMDictionaryItem>(
       super.getEntityValue(listOf("id", "createdBy", "lastUpdatedBy"))
   )*/
}