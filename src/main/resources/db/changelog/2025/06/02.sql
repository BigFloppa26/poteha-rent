--liquibase formatted sql

--changeset migration:202506_02_1
alter table app_auth alter column last_use type timestamp(6) using last_use::timestamp(6);

--changeset migration:202506_02_2
create table app_feature
(
    id   varchar primary key,
    flag boolean not null
);