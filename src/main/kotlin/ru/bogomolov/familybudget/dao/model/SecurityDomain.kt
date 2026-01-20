package ru.bogomolov.familybudget.dao.model

import java.time.LocalDateTime

/**
 * Пользователь системы.
 */
data class User(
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
   * Логин.
   */
  val login: String,
  /**
   * Пароль, в зашифрованном виде.
   */
  val password: String,
  /**
   * Данные сертификата пользователя.
   */
  val certificateData: String?,
  /**
   * Идентификатор пользователя во внешнем SSO, использующем OAuth2.
   */
  val oauth2Id: String,
) : AbstractBusinessDomain

/**
 * Роль пользователя в системе.
 */
data class Role(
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
   * Название роли.
   */
  val name: String,
  /**
   * Код роли для работы в системе.
   */
  val code: String,
) : AbstractBusinessDomain

/**
 * Матрица ролей для пользователей.
 */
data class UserRole(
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
   * Идентификатор роли.
   */
  val roleId: Long,
  /**
   * Идентификатор пользователя.
   */
  val userId: Long,
) : AbstractBusinessDomain

/**
 * Разрешение.
 */
data class Authority(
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
   * Названия разрешения.
   */
  val name: String,
) : AbstractBusinessDomain