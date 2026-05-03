--liquibase formatted sql

--changeset migration:202509_03_1
insert into app_option (id, name, enabled)
values ('9948975f-96a9-4b1a-b006-e7feee464032', 'Весла', true),
       ('015ccfd6-cb0f-4cf1-8145-95310b780ef8', 'Жилет', true),
       ('94b6233e-4438-46d0-9d6e-7eed3d65dac7', 'Фотосессия', true),
       ('b30fed00-ef3b-4dbe-921c-6a5825375a08', 'Камера хранения', true),
       ('c86da597-0e9b-476c-a56d-7eb7c1fba4af', 'Видеограф', false);

--changeset migration:202509_03_2
alter table app_boat_review rename column description to message;

--changeset migration:202509_03_3
alter table app_boat_review drop column title;