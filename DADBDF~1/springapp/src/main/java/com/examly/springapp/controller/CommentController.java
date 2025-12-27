package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.examly.springapp.model.Comment;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.GrievanceRepository;
import com.examly.springapp.repository.UserRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    
    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private GrievanceRepository grievanceRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @PostMapping
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment) {
        if (comment.getGrievance() != null && comment.getGrievance().getId() != null) {
            Optional<Grievance> grievance = grievanceRepository.findById(comment.getGrievance().getId());
            grievance.ifPresent(comment::setGrievance);
        }
        if (comment.getUser() != null && comment.getUser().getId() != null) {
            Optional<User> user = userRepository.findById(comment.getUser().getId());
            user.ifPresent(comment::setUser);
        }
        Comment saved = commentRepository.save(comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping
    public ResponseEntity<List<Comment>> getAllComments() {
        List<Comment> comments = commentRepository.findAll();
        return ResponseEntity.ok(comments);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id) {
        Optional<Comment> comment = commentRepository.findById(id);
        return comment.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long id, @RequestBody Comment commentDetails) {
        Optional<Comment> existingComment = commentRepository.findById(id);
        if (existingComment.isPresent()) {
            Comment comment = existingComment.get();
            if (commentDetails.getContent() != null) {
                comment.setContent(commentDetails.getContent());
            }
            if (commentDetails.getIsInternal() != null) {
                comment.setIsInternal(commentDetails.getIsInternal());
            }
            Comment updated = commentRepository.save(comment);
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
}