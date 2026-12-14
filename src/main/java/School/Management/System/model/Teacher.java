package School.Management.System.model;


import School.Management.System.model.enumeration.Genre;
import jakarta.persistence.*;
import org.hibernate.annotations.Type;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "TEACHER")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    public UUID id;

    @Column(name = "name",nullable = false)
    public String name;

    @Column(name = "cpf",length = 11, nullable = false,unique = true,
    columnDefinition = "VARCHAR(11)")
    public String cpf;

    @Column(name = "DATE_OF_BIRTH)")
    public LocalDate birthDate;

    @Enumerated(EnumType.STRING)
    public Genre genre;
}
