package ru.bogomolov.familybudget.dao.model

import java.time.LocalDateTime

/**
 * Запись из общероссийского справочника основных фондов.
 */
data class OKOFDictionaryItem(
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Код основного фонда.
   */
  val code: String,
  /**
   * Наименование основного фонда.
   */
  val name: String,
  /**
   * Поле autokey справочника.
   */
  val autokey: String,
  /**
   * Описание основного фонда.
   */
  val description: String?,
) : AbstractBusinessDomain

/**
 * Запись из общероссийского классификатора валют.
 */
data class CurrencyDictionaryItem(
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Код валюты.
   */
  val isoCode: Long?,
  /**
   * Наименование(RUB и другое).
   */
  val isoName: String,
  /**
   * Название валюты на русском.
   */
  val rusName: String,
  /**
   * Название валюты на английском.
   */
  val engName: String,
  /**
   * Описание валюты.
   */
  val description: String?,
) : AbstractBusinessDomain

/**
 * Запись из общероссийского классификатора стран мира.
 */
data class OKSMDictionaryItem(
  /**
   * Идентификатор.
   */
  override val id: Long?,
  /**
   * Кем создана запись(пользователь).
   */
  override val createdBy: Long?,
  /**
   * Временная метка создания записи.
   */
  override val createdAt: LocalDateTime,
  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  override val lastUpdatedBy: Long?,
  /**
   * Временная метка последнего обновления записи.
   */
  override val lastUpdatedAt: LocalDateTime?,
  /**
   * Цифровой код.
   */
  val code: Long?,
  /**
   * Наименование полное.
   */
  val fullName: String,
  /**
   * Наименование краткое.
   */
  val shortName: String,
  /**
   * Код альфа-2.
   */
  val alpha2Code: String,
  /**
   * Код альфа-3.
   */
  val alpha3Code: String,
  /**
   * autokey.
   */
  val autokey: String,
) : AbstractBusinessDomain