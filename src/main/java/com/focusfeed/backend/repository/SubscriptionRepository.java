package com.focusfeed.backend.repository;

import com.focusfeed.backend.entity.Subscription;
import com.focusfeed.backend.entity.User;
import com.focusfeed.backend.entity.Creator;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    List<Subscription> findByUser(User user);
    Optional<Subscription> findByUserAndCreator(User user, Creator creator);
    boolean existsByUserAndCreator(User user, Creator creator);
}
