package com.yakuzadle.yakuzadle.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.yakuzadle.yakuzadle.DTO.GroupDTO;
import com.yakuzadle.yakuzadle.entity.Group;
import com.yakuzadle.yakuzadle.mapper.GroupMapper;
import com.yakuzadle.yakuzadle.repositories.GroupRepository;

@Service
public class GroupService {

    private final GroupRepository groupRepository;

    public GroupService(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Transactional(readOnly = true)
    public List<GroupDTO> findAll() {
        return groupRepository.findAll().stream()
                .map(GroupMapper::toDTO)
                .toList();
    }

    @Transactional
    public GroupDTO create(GroupDTO dto) {
        Group group = new Group();
        group.setName(dto.getName());
        group.setIcon(dto.getIcon());
        return GroupMapper.toDTO(groupRepository.save(group));
    }

    // findById, update y delete siguen la misma estructura


    @Transactional(readOnly = true)
    public GroupDTO findById(Long id) {
        return GroupMapper.toDTO(getGroupOrThrow(id));
    }

    private Group getGroupOrThrow(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe el personaje con id " + id));
    }

    @Transactional
    public GroupDTO update(Long id, GroupDTO dto){

        Group group = getGroupOrThrow(id);
        applyDtoToEntity(group,dto);
        return GroupMapper.toDTO(group);
    }

    private void applyDtoToEntity(Group group, GroupDTO dto) {
       group.setName(dto.getName());
       group.setIcon(dto.getIcon());
    }

    @Transactional
    public void delete(Long id) {
        if (!groupRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "No existe el personaje con id " + id);
        }
        groupRepository.deleteById(id);
    }

}
