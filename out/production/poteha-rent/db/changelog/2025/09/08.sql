--liquibase formatted sql

--changeset migration:202509_08_1
alter table app_boat_object drop column monday;

--changeset migration:202509_08_2
alter table app_boat_object drop column tuesday;

--changeset migration:202509_08_3
alter table app_boat_object drop column wednesday;

--changeset migration:202509_08_4
alter table app_boat_object drop column thursday;

--changeset migration:202509_08_5
alter table app_boat_object drop column friday;

--changeset migration:202509_08_6
alter table app_boat_object drop column saturday;

--changeset migration:202509_08_7
alter table app_boat_object drop column sunday;

--changeset migration:202509_08_8
alter table app_boat_object rename column title to name;

--changeset migration:202509_08_9
alter table app_boat_object drop column owner_id;

--changeset migration:202509_08_10
create table app_boat_point
(
    id          uuid primary key,
    created     timestamp,
    modified    timestamp,
    monday      time[],
    tuesday     time[],
    wednesday   time[],
    thursday    time[],
    friday      time[],
    saturday    time[],
    sunday      time[],
    name        varchar,
    enabled     boolean not null,
    description text,
    owner_id    uuid
);

--changeset migration:202509_08_11
alter table app_boat_object add column point_id uuid;