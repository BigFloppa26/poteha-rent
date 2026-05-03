--liquibase formatted sql

--changeset migration:202603_01_1
create extension if not exists postgis;

--changeset migration:202603_01_2
alter table app_base add column point geometry(Point, 4326);

--changeset migration:202603_01_3
update app_base
set point = ST_SetSRID(ST_MakePoint(longitude, latitude), 4326)
where latitude is not null and longitude is not null;

--changeset migration:202603_01_4
create index idx_app_base_point on app_base using gist (point);

--changeset migration:202603_01_5
alter table app_base alter column point set not null;

--changeset migration:202603_01_6
alter table app_base drop column latitude;

--changeset migration:202603_01_7
alter table app_base drop column longitude