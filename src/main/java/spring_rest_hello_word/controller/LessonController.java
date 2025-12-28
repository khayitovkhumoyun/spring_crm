package spring_rest_hello_word.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring_rest_hello_word.entity.Lesson;
import spring_rest_hello_word.service.LessonService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {
    @Autowired
    private LessonService lessonService;

    @GetMapping
    public ResponseEntity<List<Lesson>> getAllLessons() {
        List<Lesson> lessons = lessonService.getAllLessons();
        return ResponseEntity.ok(lessons);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lesson> getLessonById(@PathVariable Integer id) {
        Optional<Lesson> lesson = lessonService.getLessonById(id);
        return lesson.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Lesson> createLesson(@RequestBody Lesson lesson) {
        Lesson createdLesson = lessonService.createLesson(lesson);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLesson);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Lesson> updateLesson(@PathVariable Integer id, @RequestBody Lesson lesson) {
        try {
            Lesson updatedLesson = lessonService.updateLesson(id, lesson);
            return ResponseEntity.ok(updatedLesson);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLesson(@PathVariable Integer id) {
        lessonService.deleteLesson(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<Lesson>> getLessonsByTeacherId(@PathVariable Integer teacherId) {
        List<Lesson> lessons = lessonService.getLessonsByTeacherId(teacherId);
        return ResponseEntity.ok(lessons);
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<Lesson>> getLessonsByGroupId(@PathVariable Integer groupId) {
        List<Lesson> lessons = lessonService.getLessonsByGroupId(groupId);
        return ResponseEntity.ok(lessons);
    }

    @GetMapping("/teacher/{teacherId}/group/{groupId}")
    public ResponseEntity<List<Lesson>> getLessonsByTeacherAndGroup(
            @PathVariable Integer teacherId,
            @PathVariable Integer groupId) {
        List<Lesson> lessons = lessonService.getLessonsByTeacherAndGroup(teacherId, groupId);
        return ResponseEntity.ok(lessons);
    }
}

