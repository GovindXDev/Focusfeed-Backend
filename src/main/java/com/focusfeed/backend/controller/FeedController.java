package com.focusfeed.backend.controller;

import com.focusfeed.backend.dto.PostDTO;
import com.focusfeed.backend.service.FeedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feed")
public class FeedController {

    private final FeedService feedService;

    public FeedController(FeedService feedService) {
        this.feedService = feedService;
    }

    @GetMapping
    public ResponseEntity<List<PostDTO>> getFeed(@RequestParam String email) {
        return ResponseEntity.ok(feedService.getFeedForUser(email));
    }
}