--liquibase formatted sql

--changeset migration:202509_07_1
create table app_reserve_boat
(
    reserve_id uuid,
    boat_id    uuid,
    primary key (reserve_id, boat_id)
);

--changeset migration:202509_07_2
create table app_reserve_option
(
    reserve_id uuid,
    option_id  uuid,
    primary key (reserve_id, option_id)
);