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
