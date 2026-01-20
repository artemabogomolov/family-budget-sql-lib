package ru.bogomolov.familybudget.dao.model

import java.time.LocalDateTime
import ru.bogomolov.familybudget.dao.enums.AuditEventType

/**
 * Событие аудита.
 */
data class AuditEvent(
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
   * Сообщение о событии.
   */
  val message: String,
  /**
   * Тип события.
   */
  val type: AuditEventType,
  /**
   * Дата события.
   */
  val date: LocalDateTime,
  /**
   * Признак успешности выполнения действия.
   */
  val success: Boolean,
) : AbstractBusinessDomain