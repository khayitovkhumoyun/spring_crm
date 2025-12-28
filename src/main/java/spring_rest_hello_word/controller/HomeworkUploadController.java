package spring_rest_hello_word.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring_rest_hello_word.entity.HomeworkUpload;
import spring_rest_hello_word.service.HomeworkUploadService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/homework-uploads")
public class HomeworkUploadController {
    @Autowired
    private HomeworkUploadService homeworkUploadService;

    @GetMapping
    public ResponseEntity<List<HomeworkUpload>> getAllHomeworkUploads() {
        List<HomeworkUpload> homeworkUploads = homeworkUploadService.getAllHomeworkUploads();
        return ResponseEntity.ok(homeworkUploads);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HomeworkUpload> getHomeworkUploadById(@PathVariable Integer id) {
        Optional<HomeworkUpload> homeworkUpload = homeworkUploadService.getHomeworkUploadById(id);
        return homeworkUpload.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HomeworkUpload> createHomeworkUpload(@RequestBody HomeworkUpload homeworkUpload) {
        HomeworkUpload createdHomeworkUpload = homeworkUploadService.createHomeworkUpload(homeworkUpload);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHomeworkUpload);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HomeworkUpload> updateHomeworkUpload(@PathVariable Integer id, @RequestBody HomeworkUpload homeworkUpload) {
        try {
            HomeworkUpload updatedHomeworkUpload = homeworkUploadService.updateHomeworkUpload(id, homeworkUpload);
            return ResponseEntity.ok(updatedHomeworkUpload);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHomeworkUpload(@PathVariable Integer id) {
        homeworkUploadService.deleteHomeworkUpload(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<HomeworkUpload>> getHomeworkUploadsByStudentId(@PathVariable Integer studentId) {
        List<HomeworkUpload> homeworkUploads = homeworkUploadService.getHomeworkUploadsByStudentId(studentId);
        return ResponseEntity.ok(homeworkUploads);
    }

    @GetMapping("/homework/{homeworkId}")
    public ResponseEntity<List<HomeworkUpload>> getHomeworkUploadsByHomeworkId(@PathVariable Integer homeworkId) {
        List<HomeworkUpload> homeworkUploads = homeworkUploadService.getHomeworkUploadsByHomeworkId(homeworkId);
        return ResponseEntity.ok(homeworkUploads);
    }

    @GetMapping("/student/{studentId}/homework/{homeworkId}")
    public ResponseEntity<HomeworkUpload> getHomeworkUploadByStudentAndHomework(
            @PathVariable Integer studentId,
            @PathVariable Integer homeworkId) {
        Optional<HomeworkUpload> homeworkUpload = homeworkUploadService.getHomeworkUploadByStudentAndHomework(studentId, homeworkId);
        return homeworkUpload.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/unchecked")
    public ResponseEntity<List<HomeworkUpload>> getUncheckedHomeworks() {
        List<HomeworkUpload> homeworkUploads = homeworkUploadService.getUncheckedHomeworks();
        return ResponseEntity.ok(homeworkUploads);
    }
}

