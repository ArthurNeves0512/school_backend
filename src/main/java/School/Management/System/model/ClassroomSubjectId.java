package School.Management.System.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Embeddable
@Getter
@Setter
public class ClassroomSubjectId implements Serializable {
    @Column(name = "classroom_fk")
    private UUID classroomFk;
    @Column(name = "subject_fk")
    private UUID subjectFk;

    public ClassroomSubjectId(UUID classroomId,UUID subjectId){
        this.classroomFk=classroomId;
        this.subjectFk = subjectId;
    }

    @Override
    public  boolean equals(Object o){
        if(this == o) {
            return true;
        };
        if(o ==null || this.getClass() != o.getClass()){
            return false;
        }
        ClassroomSubjectId that = (ClassroomSubjectId) o;
        return Objects.equals(this.classroomFk,that.classroomFk) &&
                Objects.equals(this.subjectFk,that.subjectFk);
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.classroomFk,this.subjectFk);
    }

}
