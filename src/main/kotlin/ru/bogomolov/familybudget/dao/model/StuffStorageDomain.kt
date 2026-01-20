package ru.bogomolov.familybudget.dao.model

import java.time.LocalDate
import java.time.LocalDateTime
import ru.bogomolov.familybudget.dao.enums.MeasurementType
import ru.bogomolov.familybudget.dao.enums.StoragePlaceType
import ru.bogomolov.familybudget.dao.enums.TransportPowerMeasurementType

/*
 * В этом файле будут собраны модели, которые описывают имущество на балансе у членов семьи.
 * Движимое, недвижимое, пром товары, мелочи, продовольственные товары.
 */

/**
 * Производитель товара.
 */
data class Producer(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Наименование.
   */
  val name: String,
  /**
   * Юридический адрес производителя.
   */
  val address: Address,
  /**
   * Global Location Number. Глобальный идентификатор местоположения производителя.
   */
  val gln: String,
  /**
   * Адрес вебсайта.
   */
  val url: String?,
  /**
   * Источник информации.
   */
  val source: String,
) : AbstractBusinessDomain

/**
 * Товарная позиция(продовольствие, пром.товар).
 */
data class Product(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Наименование.
   */
  val name: String,
  /**
   * Данные qr кода, маркировки продукции.
   */
  val qrCodeData: String?,
  /**
   * Штрих-код продукции.
   */
  val barCodeData: String,
  /**
   * Количество единиц.
   */
  val amount: Long,
  /**
   * Единица измерения.
   */
  val measurement: MeasurementType,
  /**
   * Производитель.
   */
  val producerId: Long,
  /**
   * Срок годности, в днях.
   */
  val expirationDateInDays: Long,
) : AbstractBusinessDomain

/**
 * Предмет учёта(пром. товар, продовольствие).
 */
data class Thing(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Идентификатор продукта.
   */
  val productId: Long,
  /**
   * Количество купленных вещей.
   */
  val count: Long,
  /**
   * Член семьи, на которого записана вещь.
   */
  val ownerFamilyMemberId: Long,
  /**
   * Член семьи, который производил покупку.
   */
  val shoppingFamilyMemberId: Long,
  /**
   * Цена покупки(из чека в магазине).
   */
  val shoppingPrice: Long,
  /**
   * Дата покупки.
   */
  val shoppingDate: LocalDate,
) : AbstractBusinessDomain

/**
 * Сохранённый в хранилище предмет.
 */
data class StoredThing(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Идентификатор товара(продукта питания, вещи), "списанной"(потраченной) членом семьи.
   */
  val thingId: Long,
  /**
   * Фактическая дата помещение на "склад". Например, при покупке в доставке дата оформления заказа и оплаты и фактического получения
   * товара семьёй может отличаться.
   */
  val storageDate: LocalDate,
  /**
   * Количество помещённых на склад вещей.
   */
  val count: Long,
  /**
   * Идентификатор хранилища.
   */
  val storageId: Long,
  /**
   * Член семьи, положивший вещь в хранилище.
   */
  val familyMemberId: Long,
) : AbstractBusinessDomain

/**
 * Списанные предметы.
 */
data class UtilizedThing(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Идентификатор товара(продукта питания, вещи), "списанной"(потраченной) членом семьи(из помещённых в хранилище).
   */
  val storedThingId: Long,
  /**
   * Член семьи, использовавший по назначению хранимый объект.
   */
  val familyMemberId: Long,
  /**
   * Количество единиц списания.
   */
  val count: Long,
  /**
   * Дата списания(уничтожения) предмета.
   */
  val utilizationDate: LocalDate?,
) : AbstractBusinessDomain

/**
 * Объект имущества.
 */
data class PropertyObject(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Адрес объекта.
   */
  val address: Address,
  /**
   * Код по ОКОФ(общероссийский классификатор основных средств).
   */
  val okofType: Long,
  /**
   * Описание объекта недвижимого имущества.
   */
  val description: String,
) : AbstractBusinessDomain

/**
 * Объект недвижимости.
 */
data class UnmovableObjectData(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Идентификатор объекта имущества, к которому привязаны данные свойства.
   */
  val propertyId: Long,
  /**
   * Общая площадь объекта.
   */
  val square: Long,
  /**
   * Жилая площадь.
   */
  val livingArea: Long,
  /**
   * Число комнат или помещений.
   */
  val roomCount: Long,
  /**
   * Кадастровый номер, натуральный ключ.
   */
  val cadastrNumber: String,
  /**
   * Кадастровая стоимость.
   */
  val cadastrPrice: Long,
) : AbstractBusinessDomain

/**
 * Транспортное средство.
 */
data class TransportPropertyData(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Идентификатор объекта имущества, к которому привязаны данные свойства.
   */
  val propertyId: Long,
  /**
   * Мощность, в тысячных долях единицы измерения.
   */
  val power: Long?,
  /**
   * Единица измерения.
   */
  val powerMeasurementType: TransportPowerMeasurementType,
  /**
   * Механическое транспортное средство.
   */
  val mechanic: Boolean,
  /**
   * Регистрационный номер, в случае механического транспортного средства - "отсутствует".
   */
  val registrationNumber: String,
  /**
   * VIN двигателя, в случае механического транспортного средства - "отсутствует".
   */
  val vin: String,
) : AbstractBusinessDomain

/**
 * Любые другие, неучтённые ранее параметры имущества. В формате key-value
 */
data class OtherPropertyData(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Идентификатор объекта имущества, к которому привязаны данные свойства.
   */
  val propertyId: Long,
  /**
   * Данные об объекте имущества в формате key-value.
   */
  val keyValueData: String,
) : AbstractBusinessDomain

/**
 * Документ, устанавливающий право владения имуществом.
 */
data class OwnerDocument(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Член семьи, оформлявший документ.
   */
  val familyMemberId: Long,
  /**
   * Номер документа.
   */
  val number: String,
  /**
   * Номер серии документа.
   */
  val seriesNumber: String,
  /**
   * Дата регистрации объекта.
   */
  val registerDate: LocalDate,
  /**
   * Название документа.
   */
  val name: String,
  /**
   * Описание документа.
   */
  val description: String?,
) : AbstractBusinessDomain

/**
 * Имущество.
 */
data class Property(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Объект недвижимого имущества.
   */
  val objectId: Long,
  /**
   * Член семьи, на которого записан объект недвижимого имущества.
   */
  val ownerFamilyMemberId: Long,
  /**
   * Член семьи, который производил покупку.
   */
  val shoppingFamilyMemberId: Long,
  /**
   * Доля владения имуществом(у владельца).
   */
  val ownerPercent: Long,
  /**
   * Реквизиты документа, устанавливающие право владения объектом недвижимого имущества.
   */
  val ownerDocumentId: Long,
  /**
   * Цена покупки объекта имущества.
   */
  val shoppingPrice: Long,
  /**
   * Дата покупки.
   */
  val shoppingDate: LocalDate,
  /**
   * Фактическая цена продажи.
   */
  val releasePrice: Long?,
  /**
   * Дата продажи имущества.
   */
  val releaseDate: LocalDate?,
) : AbstractBusinessDomain

/**
 * Место хранения.
 */
data class ThingStoragePlace(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Тип хранилища.
   */
  val type: StoragePlaceType,
  /**
   * Идентификатор объекта хранилища.
   */
  val objectId: Long,
  /**
   * Комментарий по поводу места хранения внутри хранилища.
   */
  val comment: String,
) : AbstractBusinessDomain