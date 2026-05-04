--liquibase formatted sql

--changeset migration:20260501_01_1
alter table app_base add column phone_number varchar(64);