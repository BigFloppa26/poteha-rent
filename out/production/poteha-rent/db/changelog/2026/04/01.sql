--liquibase formatted sql

--changeset migration:20260401_01_1
alter table app_base add column monday_start_time time;

--changeset migration:20260401_01_2
alter table app_base add column monday_end_time time;

--changeset migration:20260401_01_3
alter table app_base add column tuesday_start_time time;

--changeset migration:20260401_01_4
alter table app_base add column tuesday_end_time time;

--changeset migration:20260401_01_5
alter table app_base add column wednesday_start_time time;

--changeset migration:20260401_01_6
alter table app_base add column wednesday_end_time time;

--changeset migration:20260401_01_7
alter table app_base add column thursday_start_time time;

--changeset migration:20260401_01_8
alter table app_base add column thursday_end_time time;

--changeset migration:20260401_01_9
alter table app_base add column friday_start_time time;

--changeset migration:20260401_01_10
alter table app_base add column friday_end_time time;

--changeset migration:20260401_01_11
alter table app_base add column saturday_start_time time;

--changeset migration:20260401_01_12
alter table app_base add column saturday_end_time time;

--changeset migration:20260401_01_13
alter table app_base add column sunday_start_time time;

--changeset migration:20260401_01_14
alter table app_base add column sunday_end_time time;


--changeset migration:20260401_01_15
update app_base set
                    monday_start_time = (select min(t) from unnest(monday) as t),
                    monday_end_time   = (select max(t) from unnest(monday) as t),
                    tuesday_start_time = (select min(t) from unnest(tuesday) as t),
                    tuesday_end_time   = (select max(t) from unnest(tuesday) as t),
                    wednesday_start_time = (select min(t) from unnest(wednesday) as t),
                    wednesday_end_time   = (select max(t) from unnest(wednesday) as t),
                    thursday_start_time = (select min(t) from unnest(thursday) as t),
                    thursday_end_time   = (select max(t) from unnest(thursday) as t),
                    friday_start_time = (select min(t) from unnest(friday) as t),
                    friday_end_time   = (select max(t) from unnest(friday) as t),
                    saturday_start_time = (select min(t) from unnest(saturday) as t),
                    saturday_end_time   = (select max(t) from unnest(saturday) as t),
                    sunday_start_time = (select min(t) from unnest(sunday) as t),
                    sunday_end_time   = (select max(t) from unnest(sunday) as t)
where monday is not null or tuesday is not null or wednesday is not null
   or thursday is not null or friday is not null or saturday is not null
   or sunday is not null;

--changeset migration:20260401_01_16
alter table app_base drop column monday;

--changeset migration:20260401_01_17
alter table app_base drop column tuesday;

--changeset migration:20260401_01_18
alter table app_base drop column wednesday;

--changeset migration:20260401_01_19
alter table app_base drop column thursday;

--changeset migration:20260401_01_20
alter table app_base drop column friday;

--changeset migration:20260401_01_21
alter table app_base drop column saturday;

--changeset migration:20260401_01_22
alter table app_base drop column sunday;