create database if not exists example_abc;

use example_abc;

create table if not exists example_abc
(
    id          bigint       not null primary key auto_increment,
    name        varchar(255) not null,
    creator_id  bigint,
    create_time timestamp default now(),
    update_time timestamp default now()
);

insert into example_abc(id, name, creator_id) value (1, 'John', null);
insert into example_abc(id, name, creator_id) value (2, 'Mary', 1);
insert into example_abc(id, name, creator_id) value (3, 'Xiaomaomi', 1);
