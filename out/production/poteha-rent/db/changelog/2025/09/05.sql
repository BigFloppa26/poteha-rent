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

--changeset migration:202509_05_3
alter table app_reserve add column status varchar;

--changeset migration:202509_05_4
alter table app_reserve add column renter_id uuid;

--changeset migration:202509_05_5
alter table app_reserve add column owner_id uuid;

--changeset migration:202509_05_6
create index idx_reserve_modified on app_reserve (modified desc);

--changeset migration:202509_05_7
create index idx_reserve_renter on app_reserve (renter_id);

--changeset migration:202509_05_8
create index idx_reserve_owner on app_reserve (owner_id);

--changeset migration:202509_05_9
create index idx_reserve_status on app_reserve (status);

--changeset migration:202509_05_10
alter table app_reserve add column start_reserve timestamp(6);

--changeset migration:202509_05_11
alter table app_reserve add column end_reserve timestamp(6);