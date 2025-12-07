package com.mobile.app.controller;

import com.mobile.app.dto.ApiResponse;
import com.mobile.app.dto.PostDTO;
import com.mobile.app.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Post", description = "Post management APIs")
public class PostController {

    private final PostService postService;

    @PostMapping
    @Operation(summary = "Create a new post")
    public ResponseEntity<ApiResponse<PostDTO>> createPost(@Valid @RequestBody PostDTO postDTO, 
                                                            Authentication authentication) {
        PostDTO createdPost = postService.createPost(postDTO, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Post created successfully", createdPost));
    }

    @GetMapping
    @Operation(summary = "Get all posts")
    public ResponseEntity<ApiResponse<List<PostDTO>>> getAllPosts() {
        List<PostDTO> posts = postService.getAllPosts();
        return ResponseEntity.ok(ApiResponse.success(posts));
    }

    @GetMapping("/published")
    @Operation(summary = "Get all published posts")
    public ResponseEntity<ApiResponse<List<PostDTO>>> getPublishedPosts() {
        List<PostDTO> posts = postService.getPublishedPosts();
        return ResponseEntity.ok(ApiResponse.success(posts));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get post by ID")
    public ResponseEntity<ApiResponse<PostDTO>> getPostById(@PathVariable Long id) {
        PostDTO post = postService.getPostById(id);
        return ResponseEntity.ok(ApiResponse.success(post));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get posts by user ID")
    public ResponseEntity<ApiResponse<List<PostDTO>>> getUserPosts(@PathVariable Long userId) {
        List<PostDTO> posts = postService.getUserPosts(userId);
        return ResponseEntity.ok(ApiResponse.success(posts));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a post")
    public ResponseEntity<ApiResponse<PostDTO>> updatePost(@PathVariable Long id, 
                                                            @Valid @RequestBody PostDTO postDTO,
                                                            Authentication authentication) {
        PostDTO updatedPost = postService.updatePost(id, postDTO, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Post updated successfully", updatedPost));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a post")
    public ResponseEntity<ApiResponse<Void>> deletePost(@PathVariable Long id, 
                                                         Authentication authentication) {
        postService.deletePost(id, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Post deleted successfully", null));
    }
}
