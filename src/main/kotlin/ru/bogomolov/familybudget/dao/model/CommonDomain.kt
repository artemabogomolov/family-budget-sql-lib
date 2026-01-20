package ru.bogomolov.familybudget.dao.model

import java.time.LocalDateTime

/**
 * Объект адреса согласно справочнику ГАР от ФНС(без устаревших элементов).
 */
data class Address(
  /**
   *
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
   *
   */
  val guid: String,
  /**
   *
   */
  val postalCode: String?,
  /**
   *
   */
  val countryId: Long,
  /**
   *
   */
  val administrativeDistrict: String?,
  /**
   *
   */
  val municipalDistrict: String?,
  /**
   *
   */
  val city: String,
  /**
   *
   */
  val locality: String?,
  /**
   *
   */
  val planStructureElement: String?,
  /**
   *
   */
  val roadStreetElement: String?,
  /**
   *
   */
  val landPlot: String?,
  /**
   *
   */
  val building: String?,
  /**
   *
   */
  val room: String?,
  /**
   *
   */
  val roomInOuterRoomLimits: String?,
  /**
   *
   */
  val carPlace: String?,
) : AbstractBusinessDomain

/**
 *
 */
data class Nationality(
  /**
   *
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
   *
   */
  val name: String,
) : AbstractBusinessDomain

/**
 *
 */
data class Citizenship(
  /**
   *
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
   *
   */
  val countryId: Long,
  /**
   *
   */
  val nationality: Long,
) : AbstractBusinessDomain