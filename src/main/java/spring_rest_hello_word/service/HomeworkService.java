package spring_rest_hello_word.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.entity.Homework;
import spring_rest_hello_word.repository.HomeworkRepository;

import java.util.List;
import java.util.Optional;

@Service
public class HomeworkService {
    @Autowired
    private HomeworkRepository homeworkRepository;

    public List<Homework> getAllHomeworks() {
        return homeworkRepository.findAll();
    }

    public Optional<Homework> getHomeworkById(Integer id) {
        return homeworkRepository.findById(id);
    }

    public Homework createHomework(Homework homework) {
        return homeworkRepository.save(homework);
    }

    public Homework updateHomework(Integer id, Homework homeworkDetails) {
        Homework homework = homeworkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Homework not found with id: " + id));
        homework.setDescription(homeworkDetails.getDescription());
        return homeworkRepository.save(homework);
    }

    public void deleteHomework(Integer id) {
        homeworkRepository.deleteById(id);
    }
}

