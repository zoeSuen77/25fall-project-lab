package com.example.lab_mis.entity;

import java.time.LocalDateTime;
import java.util.Objects;


public class Notice {
    private Long id;
    private String title;
    private String content;
    private Boolean pinned; // 是否置顶
    private Long publisherId;
    private Integer status; // 1=发布, 0=草稿
    private Integer viewCount; // 查看次数
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 空构造方法
    public Notice() {}

    // 全参构造方法
    public Notice(Long id, String title, String content, Boolean pinned,
                  Long publisherId, Integer status, Integer viewCount,
                  LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.pinned = pinned;
        this.publisherId = publisherId;
        this.status = status;
        this.viewCount = viewCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getter / Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Boolean getPinned() { return pinned; }
    public void setPinned(Boolean pinned) { this.pinned = pinned; }

    public Long getPublisherId() { return publisherId; }
    public void setPublisherId(Long publisherId) { this.publisherId = publisherId; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Integer getViewCount() { return viewCount; }
    public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // toString
    @Override
    public String toString() {
        return "Notice{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", pinned=" + pinned +
                ", publisherId=" + publisherId +
                ", status=" + status +
                ", viewCount=" + viewCount +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    // equals & hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Notice)) return false;
        Notice notice = (Notice) o;
        return Objects.equals(id, notice.id) &&
                Objects.equals(title, notice.title) &&
                Objects.equals(content, notice.content) &&
                Objects.equals(pinned, notice.pinned) &&
                Objects.equals(publisherId, notice.publisherId) &&
                Objects.equals(status, notice.status) &&
                Objects.equals(viewCount, notice.viewCount) &&
                Objects.equals(createdAt, notice.createdAt) &&
                Objects.equals(updatedAt, notice.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, content, pinned, publisherId, status, viewCount, createdAt, updatedAt);
    }
}