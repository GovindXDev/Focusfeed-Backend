package com.focusfeed.backend.service;

import com.focusfeed.backend.dto.PostDTO;
import com.focusfeed.backend.entity.Creator;
import com.focusfeed.backend.repository.CreatorRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class InstagramFetcherService {

    private final CreatorRepository creatorRepository;
    private final CacheService cacheService;

    public InstagramFetcherService(CreatorRepository creatorRepository,
                                   CacheService cacheService) {
        this.creatorRepository = creatorRepository;
        this.cacheService = cacheService;
    }

    @Scheduled(fixedDelay = 3600000)
    public void fetchAllCreators() {
        List<Creator> creators = creatorRepository.findAll();
        for (Creator creator : creators) {
            try {
                List<PostDTO> posts = fetchPostsForCreator(creator);
                cacheService.savePosts(creator.getInstagramHandle(), posts);
                creator.setLastFetchedAt(LocalDateTime.now());
                creatorRepository.save(creator);
                System.out.println("Fetched posts for: " + creator.getInstagramHandle());
            } catch (Exception e) {
                System.out.println("Failed to fetch for: " + creator.getInstagramHandle() + " — " + e.getMessage());
            }
        }
    }

    public List<PostDTO> fetchPostsForCreator(Creator creator) {
        List<PostDTO> mockPosts = new ArrayList<>();

        mockPosts.add(new PostDTO(
                creator.getInstagramHandle() + "_post_1",
                "Learning tip #1 from " + creator.getInstagramHandle() + ": Consistency beats intensity every time.",
                "https://picsum.photos/400/400?random=1",
                creator.getInstagramHandle(),
                "2026-08-01T10:00:00"
        ));

        mockPosts.add(new PostDTO(
                creator.getInstagramHandle() + "_post_2",
                "Learning tip #2 from " + creator.getInstagramHandle() + ": Read for 20 minutes daily. It compounds.",
                "https://picsum.photos/400/400?random=2",
                creator.getInstagramHandle(),
                "2026-08-01T08:00:00"
        ));

        mockPosts.add(new PostDTO(
                creator.getInstagramHandle() + "_post_3",
                "Learning tip #3 from " + creator.getInstagramHandle() + ": Teach what you learn. That's how it sticks.",
                "https://picsum.photos/400/400?random=3",
                creator.getInstagramHandle(),
                "2026-07-31T20:00:00"
        ));

        return mockPosts;
    }
}