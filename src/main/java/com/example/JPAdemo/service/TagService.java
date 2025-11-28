package com.example.JPAdemo.service;

import com.example.JPAdemo.dtos.tagDtos.CreateTagDto;
import com.example.JPAdemo.dtos.tagDtos.TagDto;
import com.example.JPAdemo.entity.Tag;
import com.example.JPAdemo.exception.NotFound;
import com.example.JPAdemo.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {
    @Autowired
    private TagRepository tagRepository;

    public Tag createTag(CreateTagDto dto){
        Tag t = new Tag();
        t.setName(dto.getName());

        return tagRepository.save(t);
    }
    public List<Tag> getAllTags(){
        return tagRepository.findAll();
    }
    public Tag getTagById(String tagId){
        return tagRepository.findById(tagId).orElseThrow(()->new NotFound("Tag not found with id: "+tagId));
    }
    public Tag updateTag(TagDto dto){
        Tag t = tagRepository
                .findById(dto.getId())
                .orElseThrow(()->new NotFound("Tag not found with id: "+dto.getId()));
        t.setName(dto.getName());
        return tagRepository.save(t);
    }
}
