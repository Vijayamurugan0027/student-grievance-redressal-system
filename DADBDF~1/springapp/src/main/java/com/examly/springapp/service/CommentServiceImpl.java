package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepository;
import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {
    
    @Autowired
    private CommentRepository commentRepository;
    
    @Override
    public Comment save(Comment comment) {
        return commentRepository.save(comment);
    }
    
    @Override
    public List<Comment> findAll() {
        return commentRepository.findAll();
    }
    
    @Override
    public Optional<Comment> findById(Long id) {
        return commentRepository.findById(id);
    }
}