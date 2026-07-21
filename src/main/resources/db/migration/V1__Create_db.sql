
    CREATE TABLE users (
        id bigserial NOT NULL PRIMARY KEY,
        username text NOT NULL,
        password_hash text NOT NULL
    );

    CREATE TABLE user_roles (
        user_id int8 NOT NULL,
        role text NOT NULL,
        CONSTRAINT user_roles_pk PRIMARY KEY (user_id, role),
        CONSTRAINT user_roles_fk FOREIGN KEY (user_id) REFERENCES users(id)
    );

    INSERT INTO users (username, password_hash) VALUES
    ('admin', '$2a$10$aqtGC4Ul9BCcen5nm5dtDOUGtcfUA6TY68RfxfkNegphVJlHsp/ma'),
    ('user', '$2a$10$XRsqxghutJ6Ito23c0Jgf.Dl2.Q7LGTB78eC52Uu9lEO4d8PeJBZ.');

    INSERT INTO user_roles (user_id, role)
    SELECT id, 'ROLE_ADMIN' FROM users WHERE username = 'admin'
    UNION ALL
    SELECT id, 'ROLE_USER' FROM users WHERE username = 'user';