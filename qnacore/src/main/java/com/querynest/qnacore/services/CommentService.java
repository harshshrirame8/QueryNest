package com.querynest.qnacore.services;

import com.querynest.qnacore.adapter.CommentAdapter;
import com.querynest.qnacore.adapter.OutBoxEventAdapter;
import com.querynest.qnacore.dtos.CommentRequestDTO;
import com.querynest.qnacore.dtos.CommentResponseDTO;
import com.querynest.qnacore.dtos.CommentsForAnswerCommentResponseDTO;
import com.querynest.qnacore.jsons.EntityCommentedEventJSON;
import com.querynest.qnacore.entities.Answer;
import com.querynest.qnacore.entities.Comment;
import com.querynest.qnacore.entities.User;
import com.querynest.qnacore.exceptions.CommentCannotBeDeletedException;
import com.querynest.qnacore.exceptions.CommentCannotBeSavedException;
import com.querynest.qnacore.exceptions.CommentNotFoundException;
import com.querynest.qnacore.repositories.AnswerRepository;
import com.querynest.qnacore.repositories.CommentRepository;
import com.querynest.qnacore.repositories.OutBoxRepository;
import com.querynest.qnacore.repositories.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Optional;

import static com.querynest.qnacore.utils.NameConsts.*;

@Service
public class CommentService {
    UserRepository userRepository;
    AnswerRepository answerRepository;
    CommentRepository commentRepository;
    OutBoxRepository outBoxRepository;
    JsonMapper jsonMapper;

    public CommentService(UserRepository userRepository, AnswerRepository answerRepository, CommentRepository commentRepository, OutBoxRepository outBoxRepository, JsonMapper jsonMapper) {
        this.userRepository = userRepository;
        this.answerRepository = answerRepository;
        this.commentRepository = commentRepository;
        this.outBoxRepository = outBoxRepository;
        this.jsonMapper = jsonMapper;
    }

    @Transactional
    @CachePut(value = "comments", key = "#result.id")
    public CommentResponseDTO createComment(CommentRequestDTO requestDTO, Long userId){
        User user = this.userRepository.getReferenceById(userId);
        Answer answer = this.answerRepository.getReferenceById(requestDTO.getAnswerId());
        Comment parentComment = null;
        if(requestDTO.getCommentId() != null){
            parentComment = this.commentRepository.getReferenceById(requestDTO.getCommentId());
        }
        Comment comment = CommentAdapter.toCommentEntity(requestDTO, answer, parentComment, user);
        comment.setCommentCount(0L);
        try{
            Comment savedComment = this.commentRepository.save(comment);

            //Create a COMMENT_COUNT_UPDATED event in outbox
            if(requestDTO.getCommentId()==null){
                String payload = this.jsonMapper.writeValueAsString(new EntityCommentedEventJSON(ANSWER , requestDTO.getAnswerId()));
                this.outBoxRepository.save(OutBoxEventAdapter.toAnswerCommentCountUpdatedEvent( requestDTO.getAnswerId(), payload));
            }else{
                String payload = this.jsonMapper.writeValueAsString(new EntityCommentedEventJSON(COMMENT , requestDTO.getCommentId()));
                this.outBoxRepository.save(OutBoxEventAdapter.toCommentCommentCountUpdatedEvent(requestDTO.getCommentId(), payload));
            }
            return CommentAdapter.toCommentResponseDTO(savedComment, requestDTO.getAnswerId(), requestDTO.getCommentId());
        }catch (DataIntegrityViolationException e){
            throw new CommentCannotBeSavedException("Comment cannot be saved");
        }
    }

    @Cacheable(value = "comments", key = "#commentId")
    public CommentResponseDTO getCommentById(Long userId, Long commentId, Long answerId, Long parentCommentId){
        Optional<Comment> comment = this.commentRepository.findByIdAndAuthorId(commentId, userId);
        if(comment.isEmpty()){
            throw new CommentNotFoundException("Comment Not Found");
        }
        return CommentAdapter.toCommentResponseDTO(comment.get(),answerId,parentCommentId);
    }

    @CacheEvict(value = "comments", key = "#commentId")
    public Boolean deleteCommentById(Long userId, Long commentId){
        Optional<Comment> comment = this.commentRepository.findByIdAndAuthorId(commentId, userId);
        if(comment.isEmpty()){
            throw new CommentCannotBeDeletedException("Comment cannot be deleted");
        }
        this.commentRepository.delete(comment.get());
        return true;
    }

    @CachePut(value = "comments", key = "#result.id")
    public CommentResponseDTO updateCommentById(CommentRequestDTO requestDTO, Long userId, Long commentId , Long answerId, Long parentCommentId){
        Optional<Comment> comment = this.commentRepository.findByIdAndAuthorId(commentId,userId);
        if(comment.isEmpty()){
            throw new CommentCannotBeSavedException("Comment cannot be updated");
        }
        if(requestDTO.getContent() != null) comment.get().setContent(requestDTO.getContent());
        Comment savedComment = this.commentRepository.save(comment.get());
        return CommentAdapter.toCommentResponseDTO(savedComment, answerId, parentCommentId);
    }

    @Cacheable(value = "comments", key = " 'repliesForComment:' +  #commentId")
    public CommentsForAnswerCommentResponseDTO getRepliesForComment(Long commentId, Long answerId, Long cursorId, Integer limit){
        List<Comment> comments;
        if(cursorId == null) comments = this.commentRepository.findCommentsByParentCommentId(commentId, limit);
        else comments = this.commentRepository.findCommentsByParentCommentId(commentId,cursorId,limit);

        List<CommentResponseDTO> commentResponses = comments.stream().map(comment -> CommentAdapter.toCommentResponseDTO(comment , answerId, commentId)).toList();
        return new CommentsForAnswerCommentResponseDTO(commentResponses, comments.isEmpty() ? null : comments.getLast().getId());
    }

}
