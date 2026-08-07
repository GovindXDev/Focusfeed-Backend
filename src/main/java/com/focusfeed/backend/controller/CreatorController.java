package com.focusfeed.backend.controller;

import com.focusfeed.backend.dto.CreatorDTO;
import com.focusfeed.backend.service.CreatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creators")
public class CreatorController {

    private final CreatorService creatorService;

    public CreatorController(CreatorService creatorService) {
        this.creatorService = creatorService;
    }

    @GetMapping("/search")
    public ResponseEntity<CreatorDTO> search(@RequestParam String handle,
                                              @RequestParam String email) {
        return ResponseEntity.ok(creatorService.searchCreator(handle, email));
    }

    @PostMapping("/subscribe/{creatorId}")
    public ResponseEntity<String> subscribe(@PathVariable Long creatorId,
                                             @RequestParam String email) {
        creatorService.subscribe(email, creatorId);
        return ResponseEntity.ok("Subscribed successfully");
    }

    @DeleteMapping("/unsubscribe/{creatorId}")
    public ResponseEntity<String> unsubscribe(@PathVariable Long creatorId,
                                               @RequestParam String email) {
        creatorService.unsubscribe(email, creatorId);
        return ResponseEntity.ok("Unsubscribed successfully");
    }

    @GetMapping("/my")
    public ResponseEntity<List<CreatorDTO>> myCreators(@RequestParam String email) {
        return ResponseEntity.ok(creatorService.getMyCreators(email));
    }
}