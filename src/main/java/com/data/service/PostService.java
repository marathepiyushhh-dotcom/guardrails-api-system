package com.data.service;

import com.data.model.Post;
import com.data.model.Comment;
import com.data.repository.PostRepository;
import com.data.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final RedisService redisService;

    public PostService(PostRepository postRepository,
            CommentRepository commentRepository,
            RedisService redisService) {
    	this.postRepository = postRepository;
    	this.commentRepository = commentRepository;
    	this.redisService = redisService;
}

    public Post createPost(Post post) {
        post.setCreateAt(LocalDateTime.now());
        return postRepository.save(post);
    }
    
    public void likePost(Long postId) {
        String key = "post:" + postId + ":score";
        redisService.incrementScore(key, 20);
    }

    public Comment addComment(Long postId, Comment comment) {

        //Guardrail: max 100 replies
        String key = "post:" + postId + ":bot_count";

        Long count = redisService.incrementAndGet(key);

        if (count > 100) {
            throw new RuntimeException("Bot reply limit reached!");
        }

        comment.setPostId(postId);
        comment.setCreatedAt(LocalDateTime.now());

        redisService.incrementScore("post:" + postId + ":score", 50);
        
        if (comment.getDepthLevel() > 20) {
            throw new RuntimeException("Max depth reached!");
        }
        
        String cooldownKey = "cooldown:user:" + comment.getAuthor() + ":post:" + postId;

        if (redisService.exists(cooldownKey)) {
            throw new RuntimeException("Cooldown active! Try later.");
        }

        // set cooldown (10 minutes = 600 sec)
        redisService.setCooldown(cooldownKey, 600);
        
        redisService.pushToQueue("notifications", "New comment on post " + postId);

        return commentRepository.save(comment);
        
        
        
    }
    
    	
}