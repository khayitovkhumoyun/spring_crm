package spring_rest_hello_word.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.entity.Lesson;
import spring_rest_hello_word.repository.LessonRepository;

import java.util.List;
import java.util.Optional;

@Service
public class LessonService {
    @Autowired
    private LessonRepository lessonRepository;

    public List<Lesson> getAllLessons() {
        return lessonRepository.findAll();
    }

    public Optional<Lesson> getLessonById(Integer id) {
        return lessonRepository.findById(id);
    }

    public Lesson createLesson(Lesson lesson) {
        return lessonRepository.save(lesson);
    }

    public Lesson updateLesson(Integer id, Lesson lessonDetails) {
        Lesson lesson = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + id));
        lesson.setTitle(lessonDetails.getTitle());
        lesson.setContent(lessonDetails.getContent());
        lesson.setHomeworkId(lessonDetails.getHomeworkId());
        lesson.setVideoUrl(lessonDetails.getVideoUrl());
        lesson.setImage(lessonDetails.getImage());
        lesson.setStartTime(lessonDetails.getStartTime());
        lesson.setEndTime(lessonDetails.getEndTime());
        lesson.setTeacherId(lessonDetails.getTeacherId());
        lesson.setGroupId(lessonDetails.getGroupId());
        return lessonRepository.save(lesson);
    }

    public void deleteLesson(Integer id) {
        lessonRepository.deleteById(id);
    }

    public List<Lesson> getLessonsByTeacherId(Integer teacherId) {
        return lessonRepository.findByTeacherId(teacherId);
    }

    public List<Lesson> getLessonsByGroupId(Integer groupId) {
        return lessonRepository.findByGroupId(groupId);
    }

    public List<Lesson> getLessonsByTeacherAndGroup(Integer teacherId, Integer groupId) {
        return lessonRepository.findByTeacherIdAndGroupId(teacherId, groupId);
    }
}

