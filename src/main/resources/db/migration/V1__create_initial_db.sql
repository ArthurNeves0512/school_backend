SET search_path TO school;

CREATE TABLE IF NOT EXISTS STUDENT(
    id uuid PRIMARY KEY,
    registration_number varchar(10) unique not null,
    name text not null,
    cpf char(11) unique not null
);

CREATE TABLE IF NOT EXISTS CLASSROOM(
    id uuid PRIMARY KEY,
    room_number varchar(10) unique not null
);

CREATE TABLE IF NOT EXISTS TEACHER(
    id uuid PRIMARY KEY,
    name text not null,
    cpf char(11) not null unique,
    birth_date date
);