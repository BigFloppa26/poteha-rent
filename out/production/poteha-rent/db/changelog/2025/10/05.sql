--liquibase formatted sql

--changeset migration:202510_05_1
create table app_reserve_message
(
    id          uuid primary key,
    created     timestamp,
    reserve_id  uuid,
    user_id     uuid,
    message     text,
    attachments varchar[]
);

--changeset migration:202510_05_2
create index idx_reserve_message on app_reserve_message (created desc);

--changeset migration:202510_05_3
create index idx_reserve_reserve on app_reserve_message (reserve_id);

--changeset migration:202510_05_4
alter table app_confirm alter column payload type text using payload::text;
-- alter table app_auth alter column last_use type timestamp(6) using last_use::timestamp(6);