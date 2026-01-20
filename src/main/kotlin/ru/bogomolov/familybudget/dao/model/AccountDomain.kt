package ru.bogomolov.familybudget.dao.model

import java.time.LocalDateTime
import ru.bogomolov.familybudget.dao.enums.AccountDirection
import ru.bogomolov.familybudget.dao.enums.AccountState
import ru.bogomolov.familybudget.dao.enums.AccountTransactionState

/**
 * Операционный счёт, по которому совершаются операции семьи(члена семьи).
 */
data class Account(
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
   * Баланс счёта.
   */
  val amount: Long,
  /**
   * Номер счёта(например, PAN карты).
   */
  val numberId: Long,
  /**
   * Направление счёта: Приход или Расход.
   */
  val direction: AccountDirection,
  /**
   * Статус счёта.
   */
  val state: AccountState,
) : AbstractBusinessDomain

/**
 * Транзакция по счёту.
 */
data class AccountTransaction(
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
   * Счёт-источник.
   */
  val sourceAccountId: Long,
  /**
   * Счёт приёмник.
   */
  val targetAccountId: Long,
  /**
   * Сумма транзакции.
   */
  val amount: Long,
  /**
   * Назначение платежа.
   */
  val comment: String,
  /**
   * Статус платежа.
   */
  val state: AccountTransactionState,
) : AbstractBusinessDomain

/**
 * Личный счёт члена семьи.
 */
data class FamilyMemberAccount(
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
   * Идентификатор члена семьи.
   */
  val familyMemberId: Long,
  /**
   * Идентификатор счёта.
   */
  val accountId: Long,
) : AbstractBusinessDomain

/**
 * Личный счёт члена семьи.
 */
data class FamilyAccount(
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
   * Идентификатор семьи.
   */
  val familyId: Long,
  /**
   * Идентификатор счёта.
   */
  val accountId: Long,
) : AbstractBusinessDomain

/**
 * Номер счёта.
 */
data class AccountNumber(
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
   * Номер счёта в шифрованном виде.
   */
  val encryptedNumber: String,
) : AbstractBusinessDomain

/**
 * Магазин(ИП, ЮЛ), в котором приобретался товар.
 */
data class Shop(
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
   * Счёт магазина.
   */
  val accountId: Long,
  /**
   * Адрес магазина.
   */
  val addressId: Long?,
  /**
   * Вебсайт магазина.
   */
  val website: String?,
  /**
   * Наименования магазина.
   */
  val name: String,
  /**
   * Комментарий.
   */
  val comment: String?,
) : AbstractBusinessDomain