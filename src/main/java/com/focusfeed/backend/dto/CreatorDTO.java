package com.focusfeed.backend.dto;

public class CreatorDTO {
    private Long id;
    private String instagramHandle;
    private String displayName;
    private boolean subscribed;

    public CreatorDTO(Long id, String instagramHandle, String displayName, boolean subscribed) {
        this.id = id;
        this.instagramHandle = instagramHandle;
        this.displayName = displayName;
        this.subscribed = subscribed;
    }

    public Long getId() { return id; }
    public String getInstagramHandle() { return instagramHandle; }
    public String getDisplayName() { return displayName; }
    public boolean isSubscribed() { return subscribed; }
}