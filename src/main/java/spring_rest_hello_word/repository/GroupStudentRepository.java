package spring_rest_hello_word.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring_rest_hello_word.entity.GroupStudent;

import java.util.List;
import java.util.Optional;

@Repository
public interface GroupStudentRepository extends JpaRepository<GroupStudent, Integer> {
    List<GroupStudent> findByGroupId(Integer groupId);
    List<GroupStudent> findByStudentId(Integer studentId);
    Optional<GroupStudent> findByGroupIdAndStudentId(Integer groupId, Integer studentId);
    boolean existsByGroupIdAndStudentId(Integer groupId, Integer studentId);
}

