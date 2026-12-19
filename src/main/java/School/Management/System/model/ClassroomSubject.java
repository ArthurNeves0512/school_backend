package School.Management.System.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Entity
@Getter
@Setter
@Table(name = "CLASSROOM_SUBJECT")
public class ClassroomSubject {

    @EmbeddedId
    private ClassroomSubjectId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("classroomFk")
    @JoinColumn(name = "class_fk")
    private Classroom classroomFk;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("subjectFk")
    @JoinColumn(name = "subject_fk")
    private Subject subjectFk;

    @Column(name = "class_schedule",nullable = false)
    private String classSchedule;

    public ClassroomSubject(Classroom classroom,Subject subject){
        this.classroomFk = classroom;
        this.subjectFk = subject;
        this.id = new ClassroomSubjectId(classroom.getId(),subject.getId());
    }

    @Override
    public boolean equals(Object o){
        if(this ==o){
            return true;
        }
        if(o ==null || this.getClass() !=o.getClass()){
            return false;
        }
        ClassroomSubject that =(ClassroomSubject)o;
        return Objects.equals(this.subjectFk,that.subjectFk) &&
                Objects.equals(this.classroomFk,that.classroomFk);
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.classroomFk,this.subjectFk);
    }
}
