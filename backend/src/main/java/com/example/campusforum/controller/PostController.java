package com.example.campusforum.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.campusforum.dto.response.Result;
import com.example.campusforum.entity.Post;
import com.example.campusforum.entity.User;
import com.example.campusforum.service.PostLikeService;
import com.example.campusforum.service.PostService;
import com.example.campusforum.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
@Tag(name = "帖子管理", description = "帖子发布、查询、点赞、收藏")
public class PostController {

    private final PostService postService;
    private final UserService userService;
    private final PostLikeService postLikeService;

    public PostController(PostService postService, UserService userService, PostLikeService postLikeService) {
        this.postService = postService;
        this.userService = userService;
        this.postLikeService = postLikeService;
    }

    @PostMapping
    @Operation(summary = "发布帖子", description = "创建新帖子")
    public Result createPost(@RequestAttribute("userId") String userId, @RequestBody PostCreateRequest request) {
        Post post = new Post();
        post.setUserId(Long.parseLong(userId));
        post.setTitle(request.title());
        post.setContent(request.content());
        post.setImages(request.images());
        post.setCategory(request.category() != null ? request.category() : "default");
        postService.create(post);
        return Result.success(post);
    }

    @GetMapping
    @Operation(summary = "帖子列表", description = "分页获取帖子列表")
    public Result listPosts(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "new") String sort) {
        Page<Post> postPage = postService.findPosts(new Page<>(page, size), category, keyword, sort);
        return Result.success(postPage);
    }

    @GetMapping("/{id}")
    @Operation(summary = "帖子详情", description = "获取帖子详细信息")
    public Result getPostDetail(@PathVariable Long id) {
        Post post = postService.findById(id);
        if (post == null) {
            return Result.fail("帖子不存在");
        }
        postService.updateViewCount(id);
        User user = userService.getById(post.getUserId());
        Map<String, Object> result = new HashMap<>();
        result.put("post", post);
        result.put("user", user);
        return Result.success(result);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除帖子", description = "删除指定帖子")
    public Result deletePost(@RequestAttribute("userId") String userId, @PathVariable Long id) {
        Post post = postService.getById(id);
        if (post == null) {
            return Result.fail("帖子不存在");
        }
        if (!post.getUserId().equals(Long.parseLong(userId))) {
            return Result.fail("无权删除该帖子");
        }
        postService.deleteById(id);
        return Result.success("删除成功");
    }

    @PostMapping("/{id}/like")
    @Operation(summary = "点赞/取消点赞", description = "对帖子进行点赞或取消点赞")
    public Result toggleLike(@RequestAttribute("userId") String userId, @PathVariable Long id) {
        boolean liked = postLikeService.toggleLike(id, Long.parseLong(userId));
        postService.updateLikeCount(id, liked);
        return Result.success(new LikeResponse(liked));
    }

    @PostMapping("/{id}/favorite")
    @Operation(summary = "收藏/取消收藏", description = "对帖子进行收藏或取消收藏")
    public Result toggleFavorite(@RequestAttribute("userId") String userId, @PathVariable Long id) {
        boolean favorited = postLikeService.toggleLike(id, Long.parseLong(userId));
        return Result.success(new FavoriteResponse(favorited));
    }

    public record PostCreateRequest(
            @NotBlank(message = "标题不能为空") String title,
            @NotBlank(message = "内容不能为空") String content,
            String images,
            String category
    ) {}

    public record LikeResponse(boolean liked) {}

    public record FavoriteResponse(boolean favorited) {}

}
