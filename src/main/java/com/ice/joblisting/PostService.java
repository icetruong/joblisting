package com.ice.joblisting;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepo postRepo;
    private final SearchRepoImplement searchRepoImplement;

    public PostService(PostRepo postRepo, SearchRepoImplement searchRepoImplement) {
        this.postRepo = postRepo;
        this.searchRepoImplement = searchRepoImplement;
    }

    public List<Post> getAll() {
        return postRepo.findAll();
    }

    public List<Post> searchPost(String text)
    {
        return searchRepoImplement.search(text);
    }

    public Optional<Post> getPostById(String id) {
        return postRepo.findById(id);
    }

    public Post addPost(Post p) {
        // save() OK cho create (Mongo sẽ tự sinh _id nếu null)
        return postRepo.save(p);
    }

    public Post updatePost(Post p) {
        return postRepo.save(p);
    }

    public void deletePost(String id) {
        postRepo.deleteById(id);
    }


}