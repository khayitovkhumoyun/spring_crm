package spring_rest_hello_word.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.entity.HomeworkUpload;
import spring_rest_hello_word.repository.HomeworkUploadRepository;

import java.util.List;
import java.util.Optional;

@Service
public class HomeworkUploadService {
    @Autowired
    private HomeworkUploadRepository homeworkUploadRepository;

    public List<HomeworkUpload> getAllHomeworkUploads() {
        return homeworkUploadRepository.findAll();
    }

    public Optional<HomeworkUpload> getHomeworkUploadById(Integer id) {
        return homeworkUploadRepository.findById(id);
    }

    public HomeworkUpload createHomeworkUpload(HomeworkUpload homeworkUpload) {
        return homeworkUploadRepository.save(homeworkUpload);
    }

    public HomeworkUpload updateHomeworkUpload(Integer id, HomeworkUpload homeworkUploadDetails) {
        HomeworkUpload homeworkUpload = homeworkUploadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("HomeworkUpload not found with id: " + id));
        homeworkUpload.setStudentId(homeworkUploadDetails.getStudentId());
        homeworkUpload.setHomeworkId(homeworkUploadDetails.getHomeworkId());
        homeworkUpload.setFile(homeworkUploadDetails.getFile());
        homeworkUpload.setPhoto(homeworkUploadDetails.getPhoto());
        homeworkUpload.setText(homeworkUploadDetails.getText());
        homeworkUpload.setMark(homeworkUploadDetails.getMark());
        homeworkUpload.setIsChecked(homeworkUploadDetails.getIsChecked());
        return homeworkUploadRepository.save(homeworkUpload);
    }

    public void deleteHomeworkUpload(Integer id) {
        homeworkUploadRepository.deleteById(id);
    }

    public List<HomeworkUpload> getHomeworkUploadsByStudentId(Integer studentId) {
        return homeworkUploadRepository.findByStudentId(studentId);
    }

    public List<HomeworkUpload> getHomeworkUploadsByHomeworkId(Integer homeworkId) {
        return homeworkUploadRepository.findByHomeworkId(homeworkId);
    }

    public Optional<HomeworkUpload> getHomeworkUploadByStudentAndHomework(Integer studentId, Integer homeworkId) {
        return homeworkUploadRepository.findByStudentIdAndHomeworkId(studentId, homeworkId);
    }

    public List<HomeworkUpload> getUncheckedHomeworks() {
        return homeworkUploadRepository.findByIsChecked(false);
    }
}

