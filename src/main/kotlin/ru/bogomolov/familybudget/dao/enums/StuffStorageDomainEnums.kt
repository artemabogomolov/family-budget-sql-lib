package ru.bogomolov.familybudget.dao.enums

/**
 * Единица измерения.
 */
enum class MeasurementType {
  /**
   * Штука.
   */
  UNIT,

  /**
   * Вес.
   */
  WEIGHT,

  /**
   * Объём.
   */
  VOLUME,
}

/**
 * Единица измерения мощности транспортного средства.
 */
enum class TransportPowerMeasurementType {
  /**
   * Ватт(милли).
   */
  WATT,

  /**
   * Лошадиная сила.
   */
  HORSE_POWER,
}

/**
 * Тип места хранения.
 */
enum class StoragePlaceType {
  /**
   * Недвижимость.
   */
  UNMOVABLE_PROPERTY,

  /**
   * Транспортное средство.
   */
  TRANSPORT,

  /**
   * Любой контейнер.
   */
  CONTAINER,

  /**
   * Поверхность какого-то объекта.
   */
  SURFACE,
}