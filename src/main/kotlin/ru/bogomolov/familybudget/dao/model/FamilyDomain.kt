package ru.bogomolov.familybudget.dao.model

import java.time.LocalDate
import java.time.LocalDateTime
import ru.bogomolov.familybudget.backend.util.getAgeFromBirthDate
import ru.bogomolov.familybudget.dao.enums.FamilyPetKind
import ru.bogomolov.familybudget.dao.enums.FamilyPetType
import ru.bogomolov.familybudget.dao.enums.FamilyStatus
import ru.bogomolov.familybudget.dao.enums.HouseHoldStatus
import ru.bogomolov.familybudget.dao.enums.HouseHoldType
import ru.bogomolov.familybudget.dao.enums.IdentifiedPersonDocumentType
import ru.bogomolov.familybudget.dao.enums.Sex

/*
* Согласно последним веяниям законодательства и фактической жизни в РФ, примем следующие допущения.
* Со стороны Росстата считаются домохозяйства, а не отдельные семьи. Домохозяйство может состоять из одного человека.
* Семья, по НПА(Конституция РФ) - союз мужчины и женщины. Формально она не может состоять из одного человека.
* В большинстве случаев в нашей стране(либо по укладу) домохозяйства, которые содержат семью, но ей не равны, бывают следующих типов:
*
* 1. Несколько поколений одной семьи. Как будем считать?
* Разделим их на отдельные семьи, так как фактически бабушка и дедушка - это одна семья,
* папа и мама - это другая семья, совершеннолетние дети - это семья, образованного каждым ребёнком(из одного или двух человек противоположных полов).
* 2. Физически разные семьи(не кровные родственники), проживающие на общей территории(коммунальная квартира или коливинг, общий дом на несколько семей).
* Состав семьи удовлетворяет условиям выше и Конституции РФ.
* 3. "Общественные" домохозяйства. Общежития, воинские части, тюрьмы и т.д.
*
* В рамках этой системы будем разделять следующим образом:
* 1. Базовой, расчётной сущностью будет считаться семья
* 2. Домохозяйство в данном случае будет считаться агрегирующей сущностью.
* 3. У каждой семьи будет свой личный семейный счёт.
* 4. Домохозяйство счёта не имеет, так как в общем случае не является расчётной единицей.
*  Сумма проходящих через домохозяйство денежных средств будет расчитываться
* как сумма входящих и исходящих по всем семьям в домохозяйстве.
* 5. Каждый член семьи имеет свой расчётный счёт.
* 6. Все денежные потоки проходят через общий семейный счёт, но доступны на чтение по старшинству.
*  Т.е. родители могут видеть расходы детей, дети могут видеть только свои расходы.
* каждый супруг может скрыть часть расходов от другого супруга.
* 7. Счёт семьи может вестись раздельно, тогда супруги не будут видеть детали операций друг друга,
*  а также фактическую сумму доходов и расходов, из чего будет сформирован бюджет семьи.
* 8. Семейный счёт может работать в нескольких режимах: общий бюджет(базовый сценарий),
* раздельный бюджет(возможен на разных стадиях развода или до вступления в брак),
* а так же в рамках действующей семьи по желанию супругов и с разрешения контролирующего органа.
*
* */

/**
 * Домохозяйства.
 */
data class HouseHold(
  /**
   * Идентификатор домозяйства.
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
   * Адрес размещения физического домохозяйства.
   * */
  val address: Address,
  /**
   * Тип домохозяйства.
   */
  val type: HouseHoldType,
  /**
   * Статус домохозяйства.
   */
  val status: HouseHoldStatus,
  /**
   * Дата регистрации домохозяйства(постройки дома, другой даты, которую можно считать датой начала существования домохозяйства).
   * */
  val builtAt: LocalDate,
  /**
   * Дата завершения существования домохозяйства(снос дома, расселение, разъезд в отдельные квартиры, иное).
   */
  val finishedAt: LocalDate,
) : AbstractBusinessDomain

/**
 * Сведения о семье.
 */
data class Family(
  /**
   * Идентификатор семьи.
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
   * Название семьи(фамилия главы или фамилии супругов, по желанию).
   */
  val name: String,
  /**
   * Статус семьи.
   */
  val status: FamilyStatus,
  /**
   * Адрес регистрации семьи.
   */
  val registrationAddress: Address,
  /**
   * Место регистрации брака.
   */
  val registratorId: Long,
  /**
   * Домохозяйство, которому принадлежит семья. Одна семья может принадлежать только одному домохозяйству.
   */
  val houseHoldId: Long,
  /**
   * Дата создания записи, в момент фактического создания семьи(принято решение пойти в ЗАГС,
   * фактически появились признаки семьи, такие как ведение общего хозяйства и иное).
   */
  val builtAt: LocalDate,
  /**
   * Дата официальной регистрации брака в органах ЗАГС.
   */
  val activatedAt: LocalDate,
  /**
   * Фактическое прекращение существования семьи(принято решение о расторжении брака, более установлеенного срока,
   * например, месяц, два месяца и т.д. не ведётся совместное хозяйство, потеряны существенные признаки семьи).
   */
  val deactivatedAt: LocalDate,
  /**
   * Дата официальной записи в органах ЗАГС о прекращении семьи(даты вступления судебного решения в силу).
   */
  val finishedAt: LocalDate,
) : AbstractBusinessDomain

/**
 * Член семьи.
 */
data class FamilyMember(
  /**
   * Идентификатор члена семьи.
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
   * Ссылка на данные о человеке.
   */
  val peopleId: Long,
  /**
   * Идентификатор семьи(которой принадлежит человек).
   */
  val familyId: Long,
  /**
   * Идентификатор семьи, из которой человек пришёл(в которой он был ребёнком, после совершеннолетия стал считаться отдельной семьёй).
   * Может отсутствовать, но тогда обязательно должен быть установлен флаг fromChildHouse - из детдома, нет информации о родительской
   * семье и каких-то родственниках в принципе.
   */
  val parentFamilyId: Long?,
  /**
   * Флаг, обозначающий, что член семьи не имеет родственников(родителей).
   */
  val fromChildHouse: Boolean,
) : AbstractBusinessDomain

/**
 * Свидетельство о рождении.
 */
data class BirthCertificate(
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
   * Номер.
   */
  val number: String,
  /**
   * Номер серии.
   */
  val seriesNumber: String,
  /**
   * Орган выдачи.
   */
  val issuer: String,
  /**
   * Дата выдачи.
   */
  val issuedAt: LocalDate,
) : AbstractBusinessDomain

/**
 * Паспорт.
 * По факту это основной удостоверяющий личность документ, любой при наличии.
 */
data class IdentifiedPersonDocument(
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
   * Тип документа, удостоверяющего личность.
   */
  val type: IdentifiedPersonDocumentType,
  /**
   * Номер.
   */
  val number: String,
  /**
   * Номер серии.
   */
  val seriesNumber: String,
  /**
   * Орган выдачи.
   */
  val issuer: String,
  /**
   * Дата выдачи.
   */
  val issuedAt: LocalDate,
) : AbstractBusinessDomain

/**
 * Свидетельство о смерти.
 */
data class DeathCertificate(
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
   * Номер.
   */
  val number: String,
  /**
   * Номер серии.
   */
  val seriesNumber: String,
  /**
   * Орган выдачи.
   */
  val issuer: String,
  /**
   * Дата выдачи.
   */
  val issuedAt: LocalDate,
) : AbstractBusinessDomain

/**
 * Сведения о человеке.
 */
data class People(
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
   * Фамилия.
   * */
  val surname: String,
  /**
   * Имя.
   */
  val name: String,
  /**
   * Отчество, если присутствует.
   */
  val patronymic: String? = null,
  /**
   * Пол, неизменен при создании сущности.
   * */
  val sex: Sex,
  /**
   * Свидетельство о рождении.
   */
  val birthCertificate: BirthCertificate,
  /**
   * Дата рождения, неизмененна при создании сущности.
   * */
  val birthDate: LocalDate,
  /**
   * Основной документ удостоверяющий личность.
   */
  val identifiedPersonDocument: IdentifiedPersonDocument?,
  /**
   * Гражданство.
   */
  val citizenship: Long,
  /**
   * Свидетельство о смерти.
   */
  val deathCertificate: DeathCertificate?,
  /**
   * Дата смерти.
   */
  val deathDate: LocalDate? = null,
  /**
   * Текущий возраст, либо срок жизни в полных годах.
   */
  @Transient val age: Int = getAgeFromBirthDate(birthDate, deathDate ?: LocalDate.now()),
) : AbstractBusinessDomain

/**
 * Домашнее животное.
 * Формально к семье не относится, но будем считать, что животное, проживающее в квартире или доме,
 * является членом семьи и встаёт на довольствие кого-то из людей.
 * В разумных пределах. Т.е. одна-две-три кошки, собаки, различные виды разрешенных грызунов, птиц, земноводных(черепах, например, или змей).
 * Корова, бык, домашняя лошадь. В больших объёмах хоть и будет считаться домашним животным, вряд ли можно отнести на баланс
 * семьи. Это уже скорей будет что-то бизнесовое(например, разведение кошек, собак, лошадей или какое-то производство мяса, молока и прочее).
 * Таких животных нельзя занести на баланс семьи.
 */
data class Pet(
  /**
   * Идентификатор животного.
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
   * Имя животного(кличка).
   */
  val name: String,
  /**
   * Тип домашнего животного. Справочник.
   */
  val type: FamilyPetType,
  /**
   * Вид домашнего животного. Справочник.
   */
  val kind: FamilyPetKind,
  /**
   * Порода домашнего животного, либо "Беспородное", если она не известна.
   */
  val species: String,
  /**
   * Член семьи, за которым закреплено домашнее животное(так или иначе за конкретное животное несёт ответственность конкретный человек).
   * Даже если ухаживают более одного(включая детей).
   */
  val familyMemberId: Long,
  /**
   * Дата рождения(может быть примерная).
   */
  val birthDate: LocalDate,
  /**
   * Дата принятия в семью(например кошек из приюта, со двора).
   */
  val houseDate: LocalDate,
  /**
   * Дата смерти животного.
   */
  val deathDate: LocalDate?,
  /**
   * Текущий возраст, либо срок жизни в полных годах.
   */
  @Transient val age: Int = getAgeFromBirthDate(birthDate, deathDate ?: LocalDate.now()),
) : AbstractBusinessDomain