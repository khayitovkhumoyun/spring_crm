package spring_rest_hello_word.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring_rest_hello_word.entity.HomeworkUpload;

import java.util.List;
import java.util.Optional;

@Repository
public interface HomeworkUploadRepository extends JpaRepository<HomeworkUpload, Integer> {
    List<HomeworkUpload> findByStudentId(Integer studentId);
    List<HomeworkUpload> findByHomeworkId(Integer homeworkId);
    Optional<HomeworkUpload> findByStudentIdAndHomeworkId(Integer studentId, Integer homeworkId);
    List<HomeworkUpload> findByIsChecked(Boolean isChecked);
}

