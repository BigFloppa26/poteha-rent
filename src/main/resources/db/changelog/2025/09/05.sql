--liquibase formatted sql

--changeset migration:202509_05_1
create table app_segment
(
    id       uuid primary key,
    created  timestamp(6),
    modified timestamp(6)
);

--changeset migration:202509_05_2
create table app_reserve
(
    id       uuid primary key,
    created  timestamp(6),
    modified timestamp(6)
);