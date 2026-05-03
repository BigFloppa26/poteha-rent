--liquibase formatted sql

--changeset migration:202509_01_1
alter table app_user add column two_fa boolean;

--changeset migration:202509_01_2
update app_user set two_fa = false where two_fa is null;

--changeset migration:202509_01_3
alter table app_auth add column enabled boolean;

--changeset migration:202509_01_4
alter table app_auth drop column enabled;

--changeset migration:202509_01_5
alter table app_user rename column two_fa to confirm_auth;

--changeset migration:202509_01_6
alter table app_user add column confirm_change_pwd boolean;

--changeset migration:202509_01_7
update app_user set confirm_change_pwd = false where confirm_change_pwd is null;
alter table app_user alter column confirm_change_pwd set not null;

--changeset migration:202509_01_8
update app_user set confirm_auth = false where confirm_auth is null;
alter table app_user alter column confirm_auth set not null;