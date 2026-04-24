package com.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.model.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}
