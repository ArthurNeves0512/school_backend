package School.Management.System.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "CLASSROOM")
@Getter
@Setter
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "room_number",nullable = false,unique = true)
    private String  rooomNumber;

    @Column(name = "grade",nullable = false)
    private String grade;

    @OneToMany(mappedBy = "classroomFk",fetch = FetchType.LAZY,orphanRemoval = true)
    private List<Student> studentList;

    @OneToMany(mappedBy = "classroomFk",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ClassroomSubject> subjects;
    
    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o==null || this.getClass() != o.getClass()){
            return false;
        }
        Classroom that = (Classroom) o;
        return Objects.equals(this.grade,that.grade) &&
                Objects.equals(this.rooomNumber,that.rooomNumber);
    }

    @Override
    public int hashCode(){
        return this.getClass().hashCode();
    }

    public void addSubject(Subject subject){
        ClassroomSubject classroomSubject = new ClassroomSubject(this,subject);
        this.subjects.add(classroomSubject);
        subject.getClassrooms().add(classroomSubject);
    }

    public void removeSubject(Subject subject){
        for(Iterator<ClassroomSubject> iterator = subjects.iterator();iterator.hasNext();){
            ClassroomSubject classroomSubject = iterator.next();
                if(classroomSubject.getClassroomFk().equals(this) &&
                    classroomSubject.getSubjectFk().equals(subject)
                ){
                    iterator.remove();
                    classroomSubject.getSubjectFk().getClassrooms().remove(classroomSubject);
                    classroomSubject.setSubjectFk(null);
                    classroomSubject.setClassroomFk(null);
                }
        }
    }
}
