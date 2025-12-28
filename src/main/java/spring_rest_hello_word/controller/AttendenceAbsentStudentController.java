package spring_rest_hello_word.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring_rest_hello_word.entity.AttendenceAbsentStudent;
import spring_rest_hello_word.service.AttendenceAbsentStudentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/attendence-absent-students")
public class AttendenceAbsentStudentController {
    @Autowired
    private AttendenceAbsentStudentService attendenceAbsentStudentService;

    @GetMapping
    public ResponseEntity<List<AttendenceAbsentStudent>> getAllAttendenceAbsentStudents() {
        List<AttendenceAbsentStudent> absentStudents = attendenceAbsentStudentService.getAllAttendenceAbsentStudents();
        return ResponseEntity.ok(absentStudents);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendenceAbsentStudent> getAttendenceAbsentStudentById(@PathVariable Integer id) {
        Optional<AttendenceAbsentStudent> absentStudent = attendenceAbsentStudentService.getAttendenceAbsentStudentById(id);
        return absentStudent.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AttendenceAbsentStudent> createAttendenceAbsentStudent(@RequestBody AttendenceAbsentStudent attendenceAbsentStudent) {
        AttendenceAbsentStudent createdAbsentStudent = attendenceAbsentStudentService.createAttendenceAbsentStudent(attendenceAbsentStudent);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAbsentStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendenceAbsentStudent> updateAttendenceAbsentStudent(@PathVariable Integer id, @RequestBody AttendenceAbsentStudent attendenceAbsentStudent) {
        try {
            AttendenceAbsentStudent updatedAbsentStudent = attendenceAbsentStudentService.updateAttendenceAbsentStudent(id, attendenceAbsentStudent);
            return ResponseEntity.ok(updatedAbsentStudent);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendenceAbsentStudent(@PathVariable Integer id) {
        attendenceAbsentStudentService.deleteAttendenceAbsentStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/attendence/{attendenceId}")
    public ResponseEntity<List<AttendenceAbsentStudent>> getAbsentStudentsByAttendenceId(@PathVariable Integer attendenceId) {
        List<AttendenceAbsentStudent> absentStudents = attendenceAbsentStudentService.getAbsentStudentsByAttendenceId(attendenceId);
        return ResponseEntity.ok(absentStudents);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AttendenceAbsentStudent>> getAbsentRecordsByStudentId(@PathVariable Integer studentId) {
        List<AttendenceAbsentStudent> absentRecords = attendenceAbsentStudentService.getAbsentRecordsByStudentId(studentId);
        return ResponseEntity.ok(absentRecords);
    }
}

