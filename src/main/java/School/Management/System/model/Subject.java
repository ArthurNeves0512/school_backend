package School.Management.System.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name ="SUBJECT")
@Getter
@Setter
public class Subject {
    @Id
    private UUID id;
    @Column(name = "name",unique = true,nullable = false)
    private String name;

    @OneToMany(mappedBy ="subjectFk",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ClassroomSubject> classrooms;

    @Override
    public boolean equals(Object o){
        if(this ==o){
            return true;
        }
        if(o ==null || this.getClass()!= o.getClass()){
            return false;
        }
        Subject that = (Subject) o;
        return Objects.equals(this.name,that.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.name);
    }

}
