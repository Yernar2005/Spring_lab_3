package com.example.lab3.comment;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    CommentRepository commentRepository;

    @PostMapping
    public Comment createComment(@RequestBody Comment comment){
        return commentRepository.save(comment);

    }

    @GetMapping
    public List<Comment> getAllComments(){
        return commentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id){
        return commentRepository.findById(id).map(comment ->
                ResponseEntity.ok().body(comment)).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long id, @RequestBody  Comment commentDetails){
        return commentRepository.findById(id).map(
                existingComment -> {
                    existingComment.setText(commentDetails.getText());
                    return ResponseEntity.ok().body(commentRepository.save(existingComment));
                }
        ).orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  deleteComment(@PathVariable Long id){
        if(commentRepository.existsById(id)){
            commentRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }



}
