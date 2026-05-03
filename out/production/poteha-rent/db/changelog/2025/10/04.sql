--liquibase formatted sql

--changeset migration:202510_04_1
create table app_base
(
    id          uuid primary key,
    created     timestamp,
    modified    timestamp,
    longitude   double precision,
    latitude    double precision,
    address     varchar,
    monday      time[],
    tuesday     time[],
    wednesday   time[],
    thursday    time[],
    friday      time[],
    saturday    time[],
    sunday      time[],
    description text,
    photos      varchar[],
    enabled     boolean not null,
    name        varchar,
    owner_id    uuid
);

--changeset migration:202510_04_2
create index idx_base_owner on app_base (owner_id);

--changeset migration:202510_04_3
create index idx_base_geo on app_base (longitude, latitude);

--changeset migration:202510_04_4
create table app_base_favorite
(
    id      uuid primary key,
    base_id uuid,
    user_id uuid,
    created timestamp
);

--changeset migration:202510_04_5
create index idx_base_favorite_base on app_base_favorite (base_id);

--changeset migration:202510_04_6
create index idx_base_favorite_user on app_base_favorite (user_id);

--changeset migration:202510_04_7
create table app_base_message
(
    id       uuid primary key,
    base_id  uuid,
    user_id  uuid,
    message  text,
    hidden   boolean not null,
    reply_id uuid,
    created  timestamp
);

--changeset migration:202510_04_8
create index idx_base_message_base on app_base_message (base_id);

--changeset migration:202510_04_9
create index idx_base_message_created on app_base_message (created desc);

--changeset migration:202510_04_10
create table app_boat
(
    id                     uuid primary key,
    created                timestamp,
    modified               timestamp,
    photos                 varchar[],
    description            text,
    enabled                boolean not null,
    name                   varchar,
    base_id                uuid,
    weekend_price_per_hour numeric(32, 2),
    weekend_price_per_day  numeric(32, 2),
    weekday_price_per_hour numeric(32, 2),
    weekday_price_per_day  numeric(32, 2)
);

--changeset migration:202510_04_11
create index idx_boat_base on app_boat (base_id);

--changeset migration:202510_04_12
create table app_boat_favorite
(
    id      uuid primary key,
    boat_id uuid,
    user_id uuid,
    created timestamp
);

--changeset migration:202510_04_13
create index idx_boat_favorite_boat on app_boat_favorite (boat_id);

--changeset migration:202510_04_14
create index idx_boat_favorite_user on app_boat_favorite (user_id);

--changeset migration:202510_04_15
create table app_boat_message
(
    id       uuid primary key,
    boat_id  uuid,
    user_id  uuid,
    message  text,
    hidden   boolean not null,
    reply_id uuid,
    created  timestamp
);

--changeset migration:202510_04_16
create index idx_boat_message_boat on app_boat_message (boat_id);

--changeset migration:202510_04_17
create index idx_boat_message_created on app_boat_message (created desc);

--changeset migration:202510_04_18
drop table app_boat_option;

--changeset migration:202510_04_19
create table app_boat_option
(
    id                     uuid primary key,
    created                timestamp,
    modified               timestamp,
    description            text,
    enabled                boolean not null,
    name                   varchar,
    boat_id                uuid,
    option_id              varchar,
    weekend_price_per_hour numeric(32, 2),
    weekend_price_per_day  numeric(32, 2),
    weekday_price_per_hour numeric(32, 2),
    weekday_price_per_day  numeric(32, 2),
    weekend_fix_price      numeric(32, 2),
    weekday_fix_price      numeric(32, 2)
);

--changeset migration:202510_04_20
create index idx_boat_option_boat on app_boat_option (boat_id);

--changeset migration:202510_04_21
create index idx_boat_option_option on app_boat_option (option_id);

--changeset migration:202510_04_22
drop table app_boat_base;

--changeset migration:202510_04_23
drop table app_boat_liked;

--changeset migration:202510_04_24
drop table app_boat_object;

--changeset migration:202510_04_25
drop table app_boat_review;