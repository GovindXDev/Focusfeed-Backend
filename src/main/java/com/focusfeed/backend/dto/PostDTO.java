package com.focusfeed.backend.dto;

public class PostDTO {
    private String postId;
    private String caption;
    private String imageUrl;
    private String creatorHandle;
    private String timestamp;

    public PostDTO(String postId, String caption, String imageUrl, String creatorHandle, String timestamp) {
        this.postId = postId;
        this.caption = caption;
        this.imageUrl = imageUrl;
        this.creatorHandle = creatorHandle;
        this.timestamp = timestamp;
    }

    public String getPostId() { return postId; }
    public String getCaption() { return caption; }
    public String getImageUrl() { return imageUrl; }
    public String getCreatorHandle() { return creatorHandle; }
    public String getTimestamp() { return timestamp; }
}