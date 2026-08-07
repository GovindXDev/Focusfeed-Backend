package com.focusfeed.backend.service;

import com.focusfeed.backend.dto.CreatorDTO;
import com.focusfeed.backend.entity.Creator;
import com.focusfeed.backend.entity.Subscription;
import com.focusfeed.backend.entity.User;
import com.focusfeed.backend.repository.CreatorRepository;
import com.focusfeed.backend.repository.SubscriptionRepository;
import com.focusfeed.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreatorService {

    private final CreatorRepository creatorRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public CreatorService(CreatorRepository creatorRepository,
                          SubscriptionRepository subscriptionRepository,
                          UserRepository userRepository) {
        this.creatorRepository = creatorRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
    }

    public CreatorDTO searchCreator(String handle, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Creator creator = creatorRepository.findByInstagramHandle(handle)
                .orElseGet(() -> {
                    Creator newCreator = new Creator();
                    newCreator.setInstagramHandle(handle);
                    newCreator.setDisplayName(handle);
                    return creatorRepository.save(newCreator);
                });

        boolean subscribed = subscriptionRepository.existsByUserAndCreator(user, creator);
        return new CreatorDTO(creator.getId(), creator.getInstagramHandle(), creator.getDisplayName(), subscribed);
    }

    public void subscribe(String userEmail, Long creatorId) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Creator creator = creatorRepository.findById(creatorId)
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        if (!subscriptionRepository.existsByUserAndCreator(user, creator)) {
            Subscription subscription = new Subscription();
            subscription.setUser(user);
            subscription.setCreator(creator);
            subscriptionRepository.save(subscription);
        }
    }

    public void unsubscribe(String userEmail, Long creatorId) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Creator creator = creatorRepository.findById(creatorId)
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        subscriptionRepository.findByUserAndCreator(user, creator)
                .ifPresent(subscriptionRepository::delete);
    }

    public List<CreatorDTO> getMyCreators(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return subscriptionRepository.findByUser(user).stream()
                .map(sub -> new CreatorDTO(
                        sub.getCreator().getId(),
                        sub.getCreator().getInstagramHandle(),
                        sub.getCreator().getDisplayName(),
                        true))
                .collect(Collectors.toList());
    }
}