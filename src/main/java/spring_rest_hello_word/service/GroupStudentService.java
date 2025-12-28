package spring_rest_hello_word.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.entity.GroupStudent;
import spring_rest_hello_word.repository.GroupStudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GroupStudentService {
    @Autowired
    private GroupStudentRepository groupStudentRepository;

    public List<GroupStudent> getAllGroupStudents() {
        return groupStudentRepository.findAll();
    }

    public Optional<GroupStudent> getGroupStudentById(Integer id) {
        return groupStudentRepository.findById(id);
    }

    public GroupStudent createGroupStudent(GroupStudent groupStudent) {
        if (groupStudentRepository.existsByGroupIdAndStudentId(
                groupStudent.getGroupId(), groupStudent.getStudentId())) {
            throw new RuntimeException("Student is already in this group");
        }
        return groupStudentRepository.save(groupStudent);
    }

    public GroupStudent updateGroupStudent(Integer id, GroupStudent groupStudentDetails) {
        GroupStudent groupStudent = groupStudentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("GroupStudent not found with id: " + id));
        groupStudent.setGroupId(groupStudentDetails.getGroupId());
        groupStudent.setStudentId(groupStudentDetails.getStudentId());
        return groupStudentRepository.save(groupStudent);
    }

    public void deleteGroupStudent(Integer id) {
        groupStudentRepository.deleteById(id);
    }

    public List<GroupStudent> getGroupStudentsByGroupId(Integer groupId) {
        return groupStudentRepository.findByGroupId(groupId);
    }

    public List<GroupStudent> getGroupStudentsByStudentId(Integer studentId) {
        return groupStudentRepository.findByStudentId(studentId);
    }
}

