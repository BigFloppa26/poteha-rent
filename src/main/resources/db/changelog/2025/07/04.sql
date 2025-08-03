--liquibase formatted sql

--changeset migration:202507_04_1
alter table app_confirm add column expires_in bigint;