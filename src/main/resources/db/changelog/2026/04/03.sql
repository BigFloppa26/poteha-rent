--liquibase formatted sql

--changeset migration:20260403_01_1
alter table app_user add column photo varchar