package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
	
	
}
