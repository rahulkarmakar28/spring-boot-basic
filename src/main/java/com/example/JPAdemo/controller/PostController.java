package com.example.JPAdemo.controller;

import com.example.JPAdemo.dtos.postDtos.CreatePostDto;
import com.example.JPAdemo.dtos.postDtos.PostDto;
import com.example.JPAdemo.entity.Post;
import com.example.JPAdemo.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody CreatePostDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(dto));
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts(){
        return ResponseEntity.ok(postService.getAllPost());
    }
    @GetMapping("/{post_id}")
    public ResponseEntity<Post> getPostById(@PathVariable("post_id") String id){
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @PutMapping
    public ResponseEntity<Post> updatePost(@RequestBody PostDto dto){
        return ResponseEntity.ok(postService.updatePost(dto));
    }

    @DeleteMapping("/{post_id}")
    public ResponseEntity<Boolean> deletePost(@PathVariable("post_id") String id){
        return ResponseEntity.ok(postService.deletePost(id));
    }
}
