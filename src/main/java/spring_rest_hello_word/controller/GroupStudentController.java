package spring_rest_hello_word.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring_rest_hello_word.entity.GroupStudent;
import spring_rest_hello_word.service.GroupStudentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/group-students")
public class GroupStudentController {
    @Autowired
    private GroupStudentService groupStudentService;

    @GetMapping
    public ResponseEntity<List<GroupStudent>> getAllGroupStudents() {
        List<GroupStudent> groupStudents = groupStudentService.getAllGroupStudents();
        return ResponseEntity.ok(groupStudents);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupStudent> getGroupStudentById(@PathVariable Integer id) {
        Optional<GroupStudent> groupStudent = groupStudentService.getGroupStudentById(id);
        return groupStudent.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<GroupStudent> createGroupStudent(@RequestBody GroupStudent groupStudent) {
        try {
            GroupStudent createdGroupStudent = groupStudentService.createGroupStudent(groupStudent);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdGroupStudent);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupStudent> updateGroupStudent(@PathVariable Integer id, @RequestBody GroupStudent groupStudent) {
        try {
            GroupStudent updatedGroupStudent = groupStudentService.updateGroupStudent(id, groupStudent);
            return ResponseEntity.ok(updatedGroupStudent);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupStudent(@PathVariable Integer id) {
        groupStudentService.deleteGroupStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<GroupStudent>> getGroupStudentsByGroupId(@PathVariable Integer groupId) {
        List<GroupStudent> groupStudents = groupStudentService.getGroupStudentsByGroupId(groupId);
        return ResponseEntity.ok(groupStudents);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<GroupStudent>> getGroupStudentsByStudentId(@PathVariable Integer studentId) {
        List<GroupStudent> groupStudents = groupStudentService.getGroupStudentsByStudentId(studentId);
        return ResponseEntity.ok(groupStudents);
    }
}

