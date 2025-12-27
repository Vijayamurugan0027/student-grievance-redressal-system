package com.examly.springapp.service;

import com.examly.springapp.model.Comment;
import java.util.List;
import java.util.Optional;

public interface CommentService {
    Comment save(Comment comment);
    List<Comment> findAll();
    Optional<Comment> findById(Long id);
}