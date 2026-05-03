--liquibase formatted sql

--changeset migration:202604_02_1
alter table app_reserve add column if not exists mark_created timestamp;

--changeset migration:202604_02_2
alter table app_reserve add column if not exists mark_value double precision;

--changeset migration:202604_02_3
alter table app_reserve add column if not exists mark_message text;

--changeset migration:202604_02_4
alter table app_base add column if not exists rating_value double precision;

--changeset migration:202604_02_5
alter table app_base add column if not exists rating_updated timestamp;

--changeset migration:202604_02_6
alter table app_base add column if not exists rating_count_mark bigint;

--changeset migration:202604_02_7
alter table app_reserve add column mark_type varchar;

--changeset migration:202604_02_8
create index if not exists idx_app_base_rating_value on app_base(rating_value);
