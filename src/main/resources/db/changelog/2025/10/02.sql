--liquibase formatted sql

--changeset migration:202509_02_1
drop table app_boat_option;

--changeset migration:202509_02_2
create table app_boat_option
(
    id        uuid primary key,
    created   timestamp,
    modified  timestamp,
    option_id varchar,
    boat_id   uuid,
    name      varchar
);

--changeset migration:202509_02_3
create index idx_boat_option_option on app_boat_option (option_id);

--changeset migration:202509_02_4
create index idx_boat_option_boat on app_boat_option (boat_id);

--changeset migration:202509_02_5
drop table app_reserve_option;

--changeset migration:202509_02_6
drop table app_reserve_boat;

--changeset migration:202509_02_7
create table app_reserve_object
(
    reserve_id uuid,
    option_id  uuid,
    boat_id    uuid,
    name       varchar
);

--changeset migration:202509_02_8
create index idx_reserve_object_reserve on app_reserve_object (reserve_id);

--changeset migration:202509_02_9
create index idx_reserve_object_option on app_reserve_object (option_id);

--changeset migration:202509_02_10
create index idx_reserve_object_boat on app_reserve_object (boat_id);

--changeset migration:202509_02_11
alter table app_reserve rename column owner_id to point_id;

--changeset migration:202509_02_12
create index idx_reserve_start on app_reserve (start_reserve desc);

--changeset migration:202509_02_13
create index idx_reserve_end on app_reserve (end_reserve desc);