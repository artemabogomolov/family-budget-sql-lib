create schema dict;
--- НАЧАЛО СПРАВОЧНИКИ ---
create table if not exists dict.currency(
    id bigserial,
    created_by bigint not null,
    created_at timestamp not null,
    last_updated_by bigint not null,
    last_updated_at timestamp not null,
    iso_code bigint not null unique,
    iso_name varchar(3) not null unique ,
    eng_name varchar(255) not null,
    rus_name varchar(255) not null,
    description text
);
comment on table dict.currency is 'Справочник валют.';
comment on column dict.currency.id is 'Идентификатор записи.';
comment on column dict.currency.created_by is 'Пользователь, создавший запись.';
comment on column dict.currency.created_at is 'Время создания записи.';
comment on column dict.currency.last_updated_by is 'Пользователь, последний раз обновивший запись.';
comment on column dict.currency.last_updated_at is 'Время последнего обновления записи.';
comment on column dict.currency.iso_code is 'Трёхзначный код валюты ISO.';
comment on column dict.currency.iso_name is 'Трёхбуквенный код валюты по ISO.';
comment on column dict.currency.rus_name is 'Название валюты на русском.';
comment on column dict.currency.eng_name is 'Название валюты на английском.';
comment on column dict.currency.description is 'Описание валюты(например, список стран, где используется).';

create table dict.okof(
    id bigserial,
    created_by bigint not null,
    created_at timestamp not null,
    last_updated_by bigint not null,
    last_updated_at timestamp not null,
    code text not null unique,
    name text not null unique,
    autokey text not null,
    description text
);
comment on table dict.okof is 'Общероссийский классификатор основных фондов(ОКОФ).';
comment on column dict.okof.id is 'Идентификатор записи.';
comment on column dict.okof.created_by is 'Пользователь, создавший запись.';
comment on column dict.okof.created_at is 'Время создания записи.';
comment on column dict.okof.last_updated_by is 'Пользователь, последний раз обновивший запись.';
comment on column dict.okof.last_updated_at is 'Время последнего обновления записи.';
comment on column dict.okof.code is 'Код основного фонда.';
comment on column dict.okof.name is 'Наименование основного фонда.';
comment on column dict.okof.autokey is 'Autokey.';
comment on column dict.okof.description is 'Описание.';

create table dict.oksm(
    id bigserial,
    created_by bigint not null,
    created_at timestamp not null,
    last_updated_by bigint not null,
    last_updated_at timestamp not null,
    code bigint not null unique,
    full_name text not null,
    short_name text not null,
    alpha2_code text not null,
    alpha3_code text not null,
    autokey text not null
);

comment on table dict.oksm is 'Общероссийский классификатор стран мира(ОКСМ).';
comment on column dict.oksm.id is 'Идентификатор записи.';
comment on column dict.oksm.created_by is 'Пользователь, создавший запись.';
comment on column dict.oksm.created_at is 'Время создания записи.';
comment on column dict.oksm.last_updated_by is 'Пользователь, последний раз обновивший запись.';
comment on column dict.oksm.last_updated_at is 'Время последнего обновления записи.';
comment on column dict.oksm.code is 'Цифровой код.';
comment on column dict.oksm.full_name is 'Наименование полное.';
comment on column dict.oksm.short_name is 'Наименование полное.';
comment on column dict.oksm.alpha2_code is 'Код альфа-2.';
comment on column dict.oksm.alpha3_code is 'Код альфа-3.';
comment on column dict.oksm.autokey is 'Autokey.';

--- КОНЕЦ СПРАВОЧНИКИ ---

--- Домен "Семья" ---

