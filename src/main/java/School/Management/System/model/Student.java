package School.Management.System.model;

import School.Management.System.model.enumeration.Genre;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "registration_number",nullable = false,unique = true)
    private String registrationNumber;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "cpf",length = 11, nullable = false,unique = true,
            columnDefinition = "VARCHAR(11)")
    private String cpf;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "classroom_fk",nullable = false)
    private Classroom classroomFk;

}
