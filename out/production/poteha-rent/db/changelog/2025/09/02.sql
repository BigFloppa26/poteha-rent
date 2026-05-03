--liquibase formatted sql

--changeset migration:202509_02_1
drop table app_task;

--changeset migration:202509_02_2
drop table app_boat;

--changeset migration:202509_02_3
alter table app_boat_option drop column price;

--changeset migration:202509_02_4
alter table app_boat_option drop column include;

--changeset migration:202509_02_5
drop table app_comment;

--changeset migration:202509_02_6
create table app_boat_object
(
    id          uuid primary key,
    created     timestamp(6),
    modified    timestamp(6),
    description text,
    enabled     boolean not null,
    title       varchar,
    owner_id    uuid    not null
);

--changeset migration:202509_02_7
create index idx_boat_object_enabled on app_boat_object (enabled);

--changeset migration:202509_02_8
create index idx_boat_object_owner_id on app_boat_object (owner_id);

--changeset migration:202509_02_9
create table app_boat_review
(
    id          uuid primary key,
    created     timestamp(6),
    modified    timestamp(6),
    description text,
    enabled     boolean not null,
    title       varchar,
    author_id   uuid    not null,
    boat_id     uuid    not null
);

--changeset migration:202509_02_10
create index idx_boat_review_author on app_boat_review (author_id);

--changeset migration:202509_02_11
create index idx_boat_review_enabled on app_boat_review (enabled);

--changeset migration:202509_02_12
create index idx_boat_review_boat on app_boat_review (boat_id);

--changeset migration:202509_02_13
alter table app_option add column enabled boolean;

--changeset migration:202509_02_14
update app_option set enabled = true where enabled is null;
alter table app_option alter column enabled set not null;
--rollback alter table app_option alter column enabled drop not null;

--changeset migration:202509_02_15
create index idx_option_enabled on app_option (enabled);

--changeset migration:202509_02_16
create index idx_boat_review_created on app_boat_review (created desc);