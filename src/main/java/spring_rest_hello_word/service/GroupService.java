package spring_rest_hello_word.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_rest_hello_word.entity.Group;
import spring_rest_hello_word.repository.GroupRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GroupService {
    @Autowired
    private GroupRepository groupRepository;

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public Optional<Group> getGroupById(Integer id) {
        return groupRepository.findById(id);
    }

    public Group createGroup(Group group) {
        return groupRepository.save(group);
    }

    public Group updateGroup(Integer id, Group groupDetails) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found with id: " + id));
        group.setName(groupDetails.getName());
        group.setDescription(groupDetails.getDescription());
        group.setRoom(groupDetails.getRoom());
        group.setFloor(groupDetails.getFloor());
        group.setTeacherId(groupDetails.getTeacherId());
        group.setStartedDay(groupDetails.getStartedDay());
        group.setStudentCount(groupDetails.getStudentCount());
        group.setIsActive(groupDetails.getIsActive());
        return groupRepository.save(group);
    }

    public void deleteGroup(Integer id) {
        groupRepository.deleteById(id);
    }

    public List<Group> getGroupsByTeacherId(Integer teacherId) {
        return groupRepository.findByTeacherId(teacherId);
    }

    public List<Group> getActiveGroups() {
        return groupRepository.findByIsActive(true);
    }
}

