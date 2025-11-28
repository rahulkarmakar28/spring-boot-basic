package com.example.JPAdemo.service;

import com.example.JPAdemo.dtos.postDtos.CreatePostDto;
import com.example.JPAdemo.dtos.postDtos.PostDto;
import com.example.JPAdemo.entity.Post;
import com.example.JPAdemo.entity.Tag;
import com.example.JPAdemo.entity.User;
import com.example.JPAdemo.exception.NotFound;
import com.example.JPAdemo.repository.PostRepository;
import com.example.JPAdemo.repository.TagRepository;
import com.example.JPAdemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    public PostService(PostRepository postRepository, UserRepository userRepository, TagRepository tagRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
    }

    public Post createPost(CreatePostDto dto){
        User u = userRepository
                .findById(dto.getUserId())
                .orElseThrow(()->new NotFound("User not by id: "+ dto.getUserId()));

        List<Tag> tags = new ArrayList<>();
        for(String id:dto.getTags()){
            tags.add(
                    tagRepository.findById(id).orElseThrow(()->new NotFound("Tag not found with id: "+id))
            );
        }
        Post p = new Post();
        p.setDescription(dto.getDescription());
        p.setUser(u);
        p.setTags(tags);

        return postRepository.save(p);
    }
    public List<Post> getAllPost(){
        return postRepository.findAll();
    }
    public Post getPostById(String id){
        return postRepository.findById(id).orElseThrow(()->new NotFound("Post not found with id: "+id));
    }
    public Post updatePost(PostDto dto){
        Post p = postRepository
                .findById(dto.getId())
                .orElseThrow(()->new NotFound("Post not found with id: "+dto.getId()));
        List<Tag> tags = new ArrayList<>();
        for(String id:dto.getTags()){
            tags.add(
                    tagRepository.findById(id).orElseThrow(()->new NotFound("Tag not found with id: "+id))
            );
        }
        p.setDescription(dto.getDescription());
        p.setTags(tags);

        return postRepository.save(p);
    }
    public boolean deletePost(String id){
        Post post = postRepository.findById(id).orElseThrow(()->new NotFound("Post not found with id: "+id));
        post.getTags().clear();
        postRepository.save(post);
        postRepository.delete(post);
        return true;
    }
}
