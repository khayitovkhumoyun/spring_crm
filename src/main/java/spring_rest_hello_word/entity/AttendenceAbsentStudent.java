package spring_rest_hello_word.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "attendence_absent_students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendenceAbsentStudent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "attendence_id")
    private Integer attendenceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attendence_id", insertable = false, updatable = false)
    private Attendence attendence;

    @Column(name = "student_id")
    private Integer studentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", insertable = false, updatable = false)
    private Student student;
}

