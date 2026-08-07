package com.focusfeed.backend.service;

import com.focusfeed.backend.dto.PostDTO;
import com.focusfeed.backend.entity.Subscription;
import com.focusfeed.backend.entity.User;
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

    public FeedService(SubscriptionRepository subscriptionRepository,
                       UserRepository userRepository,
                       CacheService cacheService,
                       InstagramFetcherService fetcherService) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
        this.cacheService = cacheService;
        this.fetcherService = fetcherService;
    }

    public List<PostDTO> getFeedForUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Subscription> subscriptions = subscriptionRepository.findByUser(user);
        List<PostDTO> feed = new ArrayList<>();

        for (Subscription sub : subscriptions) {
            String handle = sub.getCreator().getInstagramHandle();

            if (!cacheService.hasPosts(handle)) {
                List<PostDTO> posts = fetcherService.fetchPostsForCreator(sub.getCreator());
                cacheService.savePosts(handle, posts);
            }

            feed.addAll(cacheService.getPosts(handle));
        }

        feed.sort((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()));

        return feed;
    }
}