--liquibase formatted sql

--changeset migration:202510_03_1
create table app_boat_base
(
    id          uuid primary key,
    created     timestamp,
    modified    timestamp,
    longitude   double precision,
    latitude    double precision,
    address     varchar,
    monday      time[],
    tuesday     time[],
    wednesday   time[],
    thursday    time[],
    friday      time[],
    saturday    time[],
    sunday      time[],
    description text,
    enabled     boolean not null,
    name        varchar,
    owner_id    uuid
);

--changeset migration:202510_03_2
create index idx_boat_base_owner on app_boat_base (owner_id);

--changeset migration:202510_03_3
create index idx_boat_base_geo on app_boat_base (longitude, latitude);

--changeset migration:202510_03_4
alter table app_boat_object rename point_id to base_id;

--changeset migration:202510_03_5
alter table app_reserve rename point_id to base_id;

--changeset migration:202510_03_6
drop table app_boat_point;

--changeset migration:202510_03_7
create table app_boat_liked
(
    id      uuid primary key,
    created timestamp,
    boat_id uuid,
    user_id uuid,
    base_id uuid
);

--changeset migration:202510_03_8
create unique index idx_boat_liked_user_boat on app_boat_liked (user_id, boat_id);

--changeset migration:202510_03_9
create unique index idx_boat_liked_user_base on app_boat_liked (user_id, base_id);