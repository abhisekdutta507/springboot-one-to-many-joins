create table users
(
    id        bigint auto_increment
        primary key,
    first_name varchar(32) not null,
    last_name  varchar(32) not null,
    dob       date        not null
);

create table addresses
(
    id      bigint       auto_increment
        primary key,
    flat    varchar(64)  null,
    street  varchar(256) null,
    state   varchar(64)  not null,
    city    varchar(64)  not null,
    pincode varchar(8)   not null,
    user_id bigint       not null,
    constraint addresses__users_fk
        foreign key (user_id) references users (id)
            on delete cascade
);

