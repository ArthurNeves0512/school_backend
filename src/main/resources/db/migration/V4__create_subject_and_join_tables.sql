SET search_path TO school;

create table if not exists SUBJECT(
    id uuid primary key,
    name varchar unique
);

create table if not exists CLASSROOM_SUBJECT(
    classroom_fk uuid not null references CLASSROOM (id),
    subject_fk uuid not null references SUBJECT(id),
    class_schedule varchar not null,
    primary key(classroom_fk,subject_fk)
);

create table if not exists TEACHER_SUBJECT(
    id uuid primary key,
    subject_fk uuid,
    teacher_fk uuid,
    foreign key (subject_fk) references SUBJECT(id),
    foreign key (teacher_fk) references TEACHER(id)
);