--liquibase formatted sql

--changeset migration:202509_06_1
alter table app_boat_object add column price_per_hour numeric(32, 2);

--changeset migration:202509_06_2
alter table app_boat_object add column price_per_day numeric(32, 2);

--changeset migration:202509_06_3
alter table app_boat_object add column monday time[];

--changeset migration:202509_06_4
alter table app_boat_object add column tuesday time[];

--changeset migration:202509_06_5
alter table app_boat_object add column wednesday time[];

--changeset migration:202509_06_6
alter table app_boat_object add column thursday time[];

--changeset migration:202509_06_7
alter table app_boat_object add column friday time[];

--changeset migration:202509_06_8
alter table app_boat_object add column saturday time[];

--changeset migration:202509_06_9
alter table app_boat_object add column sunday time[];