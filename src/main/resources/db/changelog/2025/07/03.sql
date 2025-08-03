--liquibase formatted sql

--changeset migration:202507_03_1
alter table app_feature add column required boolean;

--changeset migration:202507_03_2
update app_feature set required = true;
alter table app_feature alter column required set not null;