package com.querynest.qnacore.controllers;

import com.querynest.qnacore.dtos.CreateCommentRequestDTO;
import com.querynest.qnacore.dtos.UpdateCommentRequestDTO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {

    @PostMapping("/create")
    public String createComment(@AuthenticationPrincipal Jwt jwt, @RequestBody CreateCommentRequestDTO createCommentRequestDTO) {
        return "Comment created successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Comment deleted successfully";
    }

    @GetMapping("/{id}")
    public String getComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return "Comment details";
    }

    @PatchMapping("/{id}")
    public String updateComment(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestBody UpdateCommentRequestDTO updateCommentRequestDTO) {
        return "Comment updated successfully";
    }

    @GetMapping("/list")
    public List<String> listComments(@AuthenticationPrincipal Jwt jwt, @RequestBody List<Long> ids) {
        return List.of("Comment 1", "Comment 2", "Comment 3");
    }

    @GetMapping("/{id}/replies")
    public List<String> getCommentReplies(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id, @RequestParam(required = false) Integer page, @RequestParam(required = false) Long cursor, @RequestParam(defaultValue = "10") Integer limit) {
        return List.of("Replies for comment " + id);
    }
}
