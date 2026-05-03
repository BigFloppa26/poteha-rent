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

--changeset migration:202509_07_3
alter table app_boat_object rename column price_per_hour to weekday_price_per_hour;

--changeset migration:202509_07_4
alter table app_boat_object rename column price_per_day to weekday_price_per_day;

--changeset migration:202509_07_5
alter table app_boat_object add column weekend_price_per_hour numeric(32, 2);
update app_boat_object set weekend_price_per_hour = weekday_price_per_hour;

--changeset migration:202509_07_6
alter table app_boat_object add column weekend_price_per_day numeric(32, 2);
update app_boat_object set weekend_price_per_day = weekday_price_per_day;

--changeset migration:202509_07_7
create table app_task
(
    id     varchar primary key,
    locked timestamp(6) not null
);