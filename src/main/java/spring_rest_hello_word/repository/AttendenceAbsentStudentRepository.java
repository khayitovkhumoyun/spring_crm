package spring_rest_hello_word.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring_rest_hello_word.entity.AttendenceAbsentStudent;

import java.util.List;

@Repository
public interface AttendenceAbsentStudentRepository extends JpaRepository<AttendenceAbsentStudent, Integer> {
    List<AttendenceAbsentStudent> findByAttendenceId(Integer attendenceId);
    List<AttendenceAbsentStudent> findByStudentId(Integer studentId);
}

