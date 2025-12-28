package spring_rest_hello_word.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.entity.AttendenceAbsentStudent;
import spring_rest_hello_word.repository.AttendenceAbsentStudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AttendenceAbsentStudentService {
    @Autowired
    private AttendenceAbsentStudentRepository attendenceAbsentStudentRepository;

    public List<AttendenceAbsentStudent> getAllAttendenceAbsentStudents() {
        return attendenceAbsentStudentRepository.findAll();
    }

    public Optional<AttendenceAbsentStudent> getAttendenceAbsentStudentById(Integer id) {
        return attendenceAbsentStudentRepository.findById(id);
    }

    public AttendenceAbsentStudent createAttendenceAbsentStudent(AttendenceAbsentStudent attendenceAbsentStudent) {
        return attendenceAbsentStudentRepository.save(attendenceAbsentStudent);
    }

    public AttendenceAbsentStudent updateAttendenceAbsentStudent(Integer id, AttendenceAbsentStudent attendenceAbsentStudentDetails) {
        AttendenceAbsentStudent attendenceAbsentStudent = attendenceAbsentStudentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AttendenceAbsentStudent not found with id: " + id));
        attendenceAbsentStudent.setAttendenceId(attendenceAbsentStudentDetails.getAttendenceId());
        attendenceAbsentStudent.setStudentId(attendenceAbsentStudentDetails.getStudentId());
        return attendenceAbsentStudentRepository.save(attendenceAbsentStudent);
    }

    public void deleteAttendenceAbsentStudent(Integer id) {
        attendenceAbsentStudentRepository.deleteById(id);
    }

    public List<AttendenceAbsentStudent> getAbsentStudentsByAttendenceId(Integer attendenceId) {
        return attendenceAbsentStudentRepository.findByAttendenceId(attendenceId);
    }

    public List<AttendenceAbsentStudent> getAbsentRecordsByStudentId(Integer studentId) {
        return attendenceAbsentStudentRepository.findByStudentId(studentId);
    }
}

