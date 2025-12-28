package spring_rest_hello_word.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring_rest_hello_word.entity.Homework;
import spring_rest_hello_word.service.HomeworkService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/homeworks")
public class HomeworkController {
    @Autowired
    private HomeworkService homeworkService;

    @GetMapping
    public ResponseEntity<List<Homework>> getAllHomeworks() {
        List<Homework> homeworks = homeworkService.getAllHomeworks();
        return ResponseEntity.ok(homeworks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Homework> getHomeworkById(@PathVariable Integer id) {
        Optional<Homework> homework = homeworkService.getHomeworkById(id);
        return homework.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Homework> createHomework(@RequestBody Homework homework) {
        Homework createdHomework = homeworkService.createHomework(homework);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHomework);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Homework> updateHomework(@PathVariable Integer id, @RequestBody Homework homework) {
        try {
            Homework updatedHomework = homeworkService.updateHomework(id, homework);
            return ResponseEntity.ok(updatedHomework);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHomework(@PathVariable Integer id) {
        homeworkService.deleteHomework(id);
        return ResponseEntity.noContent().build();
    }
}

