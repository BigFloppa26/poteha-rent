--liquibase formatted sql

--changeset migration:202509_04_1
alter table app_user rename column password_attempts to failed_pwd_attempts;
