package com.example.campusforum.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.campusforum.dto.response.Result;
import com.example.campusforum.entity.Comment;
import com.example.campusforum.entity.Post;
import com.example.campusforum.entity.User;
import com.example.campusforum.service.CommentLikeService;
import com.example.campusforum.service.CommentService;
import com.example.campusforum.service.PostService;
import com.example.campusforum.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
@Tag(name = "评论管理", description = "评论发布、查询、点赞")
public class CommentController {

    private final CommentService commentService;
    private final PostService postService;
    private final UserService userService;
    private final CommentLikeService commentLikeService;

    public CommentController(CommentService commentService, PostService postService,
                            UserService userService, CommentLikeService commentLikeService) {
        this.commentService = commentService;
        this.postService = postService;
        this.userService = userService;
        this.commentLikeService = commentLikeService;
    }

    @PostMapping
    @Operation(summary = "发布评论", description = "对帖子发表评论")
    public Result createComment(@RequestAttribute("userId") String userId, @RequestBody CommentCreateRequest request) {
        Post post = postService.getById(request.postId());
        if (post == null) {
            return Result.fail("帖子不存在");
        }
        Comment comment = new Comment();
        comment.setPostId(request.postId());
        comment.setUserId(Long.parseLong(userId));
        comment.setParentId(request.parentId() != null ? request.parentId() : 0L);
        comment.setReplyToUserId(request.replyToUserId());
        comment.setContent(request.content());
        commentService.create(comment);
        postService.updateCommentCount(request.postId(), true);
        return Result.success(comment);
    }

    @GetMapping
    @Operation(summary = "评论列表", description = "分页获取帖子评论")
    public Result listComments(
            @RequestParam Long postId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<Comment> commentPage = commentService.findCommentsByPostId(postId, new Page<>(page, size));
        List<Comment> comments = commentPage.getRecords();
        for (Comment comment : comments) {
            User user = userService.getById(comment.getUserId());
            comment.setContent(comment.getContent() + "|user:" + (user != null ? user.getUsername() : "匿名"));
        }
        return Result.success(commentPage);
    }

    @GetMapping("/{id}/replies")
    @Operation(summary = "回复列表", description = "获取评论的回复")
    public Result getReplies(@PathVariable Long id) {
        List<Comment> replies = commentService.findByParentId(id);
        return Result.success(replies);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除评论", description = "删除指定评论")
    public Result deleteComment(@RequestAttribute("userId") String userId, @PathVariable Long id) {
        Comment comment = commentService.getById(id);
        if (comment == null) {
            return Result.fail("评论不存在");
        }
        if (!comment.getUserId().equals(Long.parseLong(userId))) {
            return Result.fail("无权删除该评论");
        }
        Long postId = comment.getPostId();
        commentService.deleteById(id);
        postService.updateCommentCount(postId, false);
        return Result.success("删除成功");
    }

    @PostMapping("/{id}/like")
    @Operation(summary = "评论点赞", description = "对评论进行点赞或取消点赞")
    public Result toggleLike(@RequestAttribute("userId") String userId, @PathVariable Long id) {
        boolean liked = commentLikeService.toggleLike(id, Long.parseLong(userId));
        commentService.updateLikeCount(id, liked);
        return Result.success(new LikeResponse(liked));
    }

    public record CommentCreateRequest(
            Long postId,
            @NotBlank(message = "评论内容不能为空") String content,
            Long parentId,
            Long replyToUserId
    ) {}

    public record LikeResponse(boolean liked) {}

}
