package com.ice.joblisting;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController
{
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public List<Post> getAllPost()
    {
        return postService.getAll();
    }

    @GetMapping("/search")
    public List<Post> searchPost(@RequestParam String text)
    {
        return postService.searchPost(text);
    }

    @PostMapping
    public Post addPost(@RequestBody Post post)
    {
        return postService.addPost(post);
    }



}
