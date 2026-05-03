--liquibase formatted sql

--changeset migration:202509_09_1
alter table app_feature alter column id type varchar using id::varchar;
update app_feature set id = key;

--changeset migration:202509_09_2
alter table app_feature drop column key;
alter table app_feature drop column created;
alter table app_feature drop column modified;
alter table app_feature drop column required;

--changeset migration:202509_09_3
create table app_regular
(
    id    varchar primary key,
    value varchar not null
);

--changeset migration:202509_09_4
drop table app_region;

--changeset migration:202509_09_5
drop table app_option;
create table app_option
(
    id   varchar primary key,
    name varchar not null
);

--changeset migration:202509_09_6
alter table app_boat_option alter column option_id type varchar using option_id::varchar;

--changeset migration:202509_09_7
alter table app_reserve_option alter column option_id type varchar using option_id::varchar;

--changeset migration:202509_09_8
insert into app_option (id, name)
values ('PHOTOGRAPHER', 'Фотограф'),
       ('VIDEOGRAPHER', 'Видеограф'),
       ('MUSIC_COLUMN', 'Музыкальная колонка'),
       ('PHONE_CASE', 'Чехол для телефона'),
       ('INSTRUCTOR', 'Инструктор'),
       ('PADDLE', 'Весло'),
       ('VEST', 'Жилет');

--changeset migration:202509_09_9
create index idx_option_name on app_option (name);