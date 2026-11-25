package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.CommentRequestDTO;
import com.querynest.qnacore.dtos.CommentResponseDTO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {

    @PostMapping("/create")
    public CommentResponseDTO createComment(@AuthenticationPrincipal Jwt jwt, @RequestBody CommentRequestDTO createCommentRequestDTO) {
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Comment deleted successfully";
    }

    @GetMapping("/{id}")
    public CommentResponseDTO getComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return null;
    }

    @PatchMapping("/{id}")
    public CommentResponseDTO updateComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestBody CommentResponseDTO updateCommentRequestDTO) {
        return null;
    }

    @GetMapping("/list")
    public List<CommentResponseDTO> listComments(@AuthenticationPrincipal Jwt jwt, @RequestBody List<Long> ids) {
        return null;
    }

    @GetMapping("/{id}/replies")
    public List<CommentResponseDTO> getRepliesForComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestParam(required = false) Integer page, @RequestParam(required = false) Long cursor, @RequestParam(defaultValue = "10") Integer limit) {
        return null;
    }
}
