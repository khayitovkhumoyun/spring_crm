package spring_rest_hello_word.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring_rest_hello_word.entity.Homework;

@Repository
public interface HomeworkRepository extends JpaRepository<Homework, Integer> {
}

