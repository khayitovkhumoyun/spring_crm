package spring_rest_hello_word.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring_rest_hello_word.entity.Lesson;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Integer> {
    List<Lesson> findByTeacherId(Integer teacherId);
    List<Lesson> findByGroupId(Integer groupId);
    List<Lesson> findByTeacherIdAndGroupId(Integer teacherId, Integer groupId);
}

