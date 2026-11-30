#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE TABLE IF NOT EXISTS client (
        id serial primary key,
        username varchar(100),
        password varchar(255),
        role varchar(100)
    );

    -- Permission grants
    GRANT SELECT, INSERT, UPDATE, DELETE ON client TO $APP_USERNAME;

    GRANT USAGE, SELECT ON SEQUENCE client_id_seq TO $APP_USERNAME;

    INSERT INTO client (username, password)
    VALUES ('user','\$2a\$12\$OW5RrNKnsNe4tUj9PvhREeuPZN7WI3Bh3/XomQq68bWaJvOAS7rY.');
EOSQL
