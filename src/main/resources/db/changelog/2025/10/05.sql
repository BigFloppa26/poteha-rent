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