CREATE TABLE IF NOT EXISTS shop.book
(
    id bigserial NOT NULL PRIMARY KEY,
    title character varying(255),
    author character varying(255),
    genre character varying(255)
);

ALTER TABLE IF EXISTS shop.book
    OWNER to myuser;