package spring_rest_hello_word.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring_rest_hello_word.entity.Attendence;

import java.util.List;

@Repository
public interface AttendenceRepository extends JpaRepository<Attendence, Integer> {
    List<Attendence> findByTeacherId(Integer teacherId);
    List<Attendence> findByGroupId(Integer groupId);
    List<Attendence> findByLessonId(Integer lessonId);
}

