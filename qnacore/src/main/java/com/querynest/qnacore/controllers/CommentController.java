package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.CommentRequestDTO;
import com.querynest.qnacore.dtos.CommentResponseDTO;
import com.querynest.qnacore.dtos.CommentsForAnswerCommentResponseDTO;
import com.querynest.qnacore.dtos.GenericResponseDTO;
import com.querynest.qnacore.services.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {
    CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/create")
    public ResponseEntity<CommentResponseDTO> createComment(@AuthenticationPrincipal Jwt jwt, @RequestBody CommentRequestDTO createCommentRequestDTO) {
        return ResponseEntity.ok().body(this.commentService.createComment(createCommentRequestDTO, jwt.getClaim("id")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GenericResponseDTO> deleteComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        this.commentService.deleteCommentById(jwt.getClaim("id"), id);
        return ResponseEntity.ok().body(new GenericResponseDTO(HttpStatus.OK.value(), "Comment Deleted Successfully"));
    }

    @GetMapping("/{id}/answer/{answer_id}")
    public ResponseEntity<CommentResponseDTO> getComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @PathVariable("answer_id") Long answerId, @RequestParam(value="parent_comment_id", required = false) Long parentCommentId) {
        return ResponseEntity.ok().body(this.commentService.getCommentById(jwt.getClaim("id") , id , answerId ,parentCommentId ));
    }

    @PatchMapping("/{id}/answer/{answer_id}")
    public ResponseEntity<CommentResponseDTO> updateComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @PathVariable("answer_id") Long answerId, @RequestParam(value = "parent_comment_id", required = false) Long parentCommentId, @RequestBody CommentRequestDTO updateCommentRequestDTO) {
        return ResponseEntity.ok().body(this.commentService.updateCommentById(updateCommentRequestDTO , jwt.getClaim("id") , id , answerId ,parentCommentId ));
    }

    @GetMapping("/{id}/answer/{answer_id}/replies")
    public ResponseEntity<CommentsForAnswerCommentResponseDTO> getRepliesForComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @PathVariable("answer_id") Long answerId, @RequestParam(required = false) Long cursorId, @RequestParam(defaultValue = "10") Integer limit) {
        return ResponseEntity.ok().body(this.commentService.getRepliesForComment(id, answerId, cursorId, limit));
    }
}
