package com.focusfeed.backend.service;

import com.focusfeed.backend.dto.PostDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CacheService {

    private final Map<String, List<PostDTO>> postCache = new ConcurrentHashMap<>();

    public void savePosts(String creatorHandle, List<PostDTO> posts) {
        postCache.put(creatorHandle, posts);
    }

    public List<PostDTO> getPosts(String creatorHandle) {
        return postCache.getOrDefault(creatorHandle, new ArrayList<>());
    }

    public boolean hasPosts(String creatorHandle) {
        return postCache.containsKey(creatorHandle) && !postCache.get(creatorHandle).isEmpty();
    }

    public void clearCache() {
        postCache.clear();
    }
}