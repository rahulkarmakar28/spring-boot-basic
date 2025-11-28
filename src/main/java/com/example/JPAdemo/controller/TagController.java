package com.example.JPAdemo.controller;

import com.example.JPAdemo.dtos.tagDtos.CreateTagDto;
import com.example.JPAdemo.dtos.tagDtos.TagDto;
import com.example.JPAdemo.entity.Tag;
import com.example.JPAdemo.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {
    @Autowired
    private TagService tagService;

    @PostMapping
    public ResponseEntity<Tag> createTag(@RequestBody CreateTagDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(tagService.createTag(dto));
    }

    @GetMapping
    public ResponseEntity<List<Tag>> getAllTags(){
        return ResponseEntity.ok(tagService.getAllTags());
    }
    @GetMapping("/{tag_id}")
    public ResponseEntity<Tag> getTag(@PathVariable("tag_id") String id){
        return ResponseEntity.ok(tagService.getTagById(id));
    }

    @PutMapping
    public ResponseEntity<Tag> updateTag(@RequestBody TagDto dto){
        return ResponseEntity.ok(tagService.updateTag(dto));
    }
}
