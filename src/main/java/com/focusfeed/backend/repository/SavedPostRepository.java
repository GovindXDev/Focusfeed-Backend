package com.focusfeed.backend.repository;

import com.focusfeed.backend.entity.SavedPost;
import com.focusfeed.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SavedPostRepository extends JpaRepository<SavedPost, Long> {
    List<SavedPost> findByUser(User user);
    Optional<SavedPost> findByUserAndPostInstagramId(User user, String postInstagramId);
    boolean existsByUserAndPostInstagramId(User user, String postInstagramId);
}
