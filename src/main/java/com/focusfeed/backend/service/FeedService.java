package com.focusfeed.backend.service;

import com.focusfeed.backend.dto.PostDTO;
import com.focusfeed.backend.entity.Creator;
import com.focusfeed.backend.entity.Subscription;
import com.focusfeed.backend.entity.User;
import com.focusfeed.backend.repository.CreatorRepository;
import com.focusfeed.backend.repository.SubscriptionRepository;
import com.focusfeed.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeedService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final CacheService cacheService;
    private final InstagramFetcherService fetcherService;
    private final CreatorRepository creatorRepository;

    public FeedService(SubscriptionRepository subscriptionRepository,
                       UserRepository userRepository,
                       CacheService cacheService,
                       InstagramFetcherService fetcherService,
                       CreatorRepository creatorRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
        this.cacheService = cacheService;
        this.fetcherService = fetcherService;
        this.creatorRepository = creatorRepository;
    }

    public List<PostDTO> getFeedForUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Subscription> subscriptions = subscriptionRepository.findByUser(user);
        List<PostDTO> feed = new ArrayList<>();

        for (Subscription sub : subscriptions) {
            Long creatorId = sub.getCreator().getId();
            Creator creator = creatorRepository.findById(creatorId)
                    .orElse(null);

            if (creator == null) continue;

            String handle = creator.getInstagramHandle();

            if (handle == null || handle.isEmpty()) continue;

            if (!cacheService.hasPosts(handle)) {
                List<PostDTO> posts = fetcherService.fetchPostsForCreator(creator);
                cacheService.savePosts(handle, posts);
            }

            feed.addAll(cacheService.getPosts(handle));
        }

        feed.sort((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()));

        return feed;
    }
}