package spring_rest_hello_word.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring_rest_hello_word.entity.Attendence;
import spring_rest_hello_word.service.AttendenceService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/attendences")
public class AttendenceController {
    @Autowired
    private AttendenceService attendenceService;

    @GetMapping
    public ResponseEntity<List<Attendence>> getAllAttendences() {
        List<Attendence> attendences = attendenceService.getAllAttendences();
        return ResponseEntity.ok(attendences);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Attendence> getAttendenceById(@PathVariable Integer id) {
        Optional<Attendence> attendence = attendenceService.getAttendenceById(id);
        return attendence.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Attendence> createAttendence(@RequestBody Attendence attendence) {
        Attendence createdAttendence = attendenceService.createAttendence(attendence);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAttendence);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Attendence> updateAttendence(@PathVariable Integer id, @RequestBody Attendence attendence) {
        try {
            Attendence updatedAttendence = attendenceService.updateAttendence(id, attendence);
            return ResponseEntity.ok(updatedAttendence);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendence(@PathVariable Integer id) {
        attendenceService.deleteAttendence(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<Attendence>> getAttendencesByTeacherId(@PathVariable Integer teacherId) {
        List<Attendence> attendences = attendenceService.getAttendencesByTeacherId(teacherId);
        return ResponseEntity.ok(attendences);
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<Attendence>> getAttendencesByGroupId(@PathVariable Integer groupId) {
        List<Attendence> attendences = attendenceService.getAttendencesByGroupId(groupId);
        return ResponseEntity.ok(attendences);
    }

    @GetMapping("/lesson/{lessonId}")
    public ResponseEntity<List<Attendence>> getAttendencesByLessonId(@PathVariable Integer lessonId) {
        List<Attendence> attendences = attendenceService.getAttendencesByLessonId(lessonId);
        return ResponseEntity.ok(attendences);
    }
}

