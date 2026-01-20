package ru.bogomolov.familybudget.dao.model

import java.time.LocalDateTime

/**
 * Абстрактный класс сущности БД.
 */
interface AbstractDomain {
  /**
   * Идентификатор сущности.
   */

  val id: Long?
}

/**
 * Бизнес домен. Любой класс сущности должен наследоваться от него.
 */
interface AbstractBusinessDomain : AbstractDomain {
  /**
   * Кем создана запись(пользователь).
   */
  val createdBy: Long?

  /**
   * Временная метка создания записи.
   */
  val createdAt: LocalDateTime

  /**
   * Кем обновлена последний раз запись(пользователь).
   */
  val lastUpdatedBy: Long?

  /**
   * Временная метка последнего обновления записи.
   */
  val lastUpdatedAt: LocalDateTime?
}