SET search_path TO school;

alter table STUDENT
add column classroom_fk uuid,
add constraint fk_classroom_id
foreign key (classroom_fk) references CLASSROOM (id);