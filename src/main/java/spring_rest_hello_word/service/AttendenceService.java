package spring_rest_hello_word.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.entity.Attendence;
import spring_rest_hello_word.repository.AttendenceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AttendenceService {
    @Autowired
    private AttendenceRepository attendenceRepository;

    public List<Attendence> getAllAttendences() {
        return attendenceRepository.findAll();
    }

    public Optional<Attendence> getAttendenceById(Integer id) {
        return attendenceRepository.findById(id);
    }

    public Attendence createAttendence(Attendence attendence) {
        return attendenceRepository.save(attendence);
    }

    public Attendence updateAttendence(Integer id, Attendence attendenceDetails) {
        Attendence attendence = attendenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendence not found with id: " + id));
        attendence.setTeacherId(attendenceDetails.getTeacherId());
        attendence.setGroupId(attendenceDetails.getGroupId());
        attendence.setLessonId(attendenceDetails.getLessonId());
        return attendenceRepository.save(attendence);
    }

    public void deleteAttendence(Integer id) {
        attendenceRepository.deleteById(id);
    }

    public List<Attendence> getAttendencesByTeacherId(Integer teacherId) {
        return attendenceRepository.findByTeacherId(teacherId);
    }

    public List<Attendence> getAttendencesByGroupId(Integer groupId) {
        return attendenceRepository.findByGroupId(groupId);
    }

    public List<Attendence> getAttendencesByLessonId(Integer lessonId) {
        return attendenceRepository.findByLessonId(lessonId);
    }
}

