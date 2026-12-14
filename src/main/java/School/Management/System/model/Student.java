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
    public UUID id;

    @Column(name = "registration_number",nullable = false,unique = true)
    public String registrationNumber;

    @Column(name = "name",nullable = false)
    public String name;

    @Column(name = "cpf",length = 11, nullable = false,unique = true,
            columnDefinition = "VARCHAR(11)")
    public String cpf;

    @Enumerated(EnumType.STRING)
    public Genre genre;
}
