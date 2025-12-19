insert into users (id, username, password)
values
    (1, 'admin', 'adminPassword'),
    (2, 'user1', 'userPassword1'),
    (3, 'user2', 'userPassword2')
    ;

insert into user_role (user_id, roles)
values
    (1, 'USER'), (1, 'ADMIN'),
    (2, 'USER'),
    (3, 'USER')
    ;