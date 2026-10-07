package com.yakuzadle.yakuzadle.mapper;

import com.yakuzadle.yakuzadle.DTO.GroupDTO;
import com.yakuzadle.yakuzadle.entity.Group;

public class GroupMapper {

    public static GroupDTO toDTO(Group group){
        return new GroupDTO(group.getId(),group.getName(),group.getIcon());
    }

    public static Group tEntity(GroupDTO group){
        return new Group(group.getId(),group.getName(),group.getIcon());
    }


}
