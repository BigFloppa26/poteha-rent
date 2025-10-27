--liquibase formatted sql

--changeset migration:202509_01_1
alter table app_user add column two_fa boolean;

--changeset migration:202509_01_2
update app_user set two_fa = false where two_fa is null;

--changeset migration:202509_01_3
alter table app_auth add column enabled boolean;