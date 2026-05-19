package com.focusfeed.backend.repository;

import com.focusfeed.backend.entity.Creator;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CreatorRepository extends JpaRepository<Creator, Long> {
    Optional<Creator> findByInstagramHandle(String handle);
}
