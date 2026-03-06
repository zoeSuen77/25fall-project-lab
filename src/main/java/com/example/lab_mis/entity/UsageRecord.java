package com.example.lab_mis.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class UsageRecord {
    private Long id;
    private Long reservationId;
    private Long userId;
    private Long labId;
    private LocalDateTime signInTime;
    private LocalDateTime signOutTime;
    private Integer usageDuration; // 使用时长（分钟）
    private Integer status; // 0=未签到, 1=已签到, 2=已签退
    private String signInRemark;
    private String signOutRemark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 空构造方法
    public UsageRecord() {}

    // 全参构造方法
    public UsageRecord(Long id, Long reservationId, Long userId, Long labId,
                       LocalDateTime signInTime, LocalDateTime signOutTime,
                       Integer usageDuration, Integer status,
                       String signInRemark, String signOutRemark,
                       LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.reservationId = reservationId;
        this.userId = userId;
        this.labId = labId;
        this.signInTime = signInTime;
        this.signOutTime = signOutTime;
        this.usageDuration = usageDuration;
        this.status = status;
        this.signInRemark = signInRemark;
        this.signOutRemark = signOutRemark;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getter / Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getLabId() { return labId; }
    public void setLabId(Long labId) { this.labId = labId; }

    public LocalDateTime getSignInTime() { return signInTime; }
    public void setSignInTime(LocalDateTime signInTime) { this.signInTime = signInTime; }

    public LocalDateTime getSignOutTime() { return signOutTime; }
    public void setSignOutTime(LocalDateTime signOutTime) { this.signOutTime = signOutTime; }

    public Integer getUsageDuration() { return usageDuration; }
    public void setUsageDuration(Integer usageDuration) { this.usageDuration = usageDuration; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public String getSignInRemark() { return signInRemark; }
    public void setSignInRemark(String signInRemark) { this.signInRemark = signInRemark; }

    public String getSignOutRemark() { return signOutRemark; }
    public void setSignOutRemark(String signOutRemark) { this.signOutRemark = signOutRemark; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // toString
    @Override
    public String toString() {
        return "UsageRecord{" +
                "id=" + id +
                ", reservationId=" + reservationId +
                ", userId=" + userId +
                ", labId=" + labId +
                ", signInTime=" + signInTime +
                ", signOutTime=" + signOutTime +
                ", usageDuration=" + usageDuration +
                ", status=" + status +
                ", signInRemark='" + signInRemark + '\'' +
                ", signOutRemark='" + signOutRemark + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    // equals / hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UsageRecord)) return false;
        UsageRecord that = (UsageRecord) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(reservationId, that.reservationId) &&
                Objects.equals(userId, that.userId) &&
                Objects.equals(labId, that.labId) &&
                Objects.equals(signInTime, that.signInTime) &&
                Objects.equals(signOutTime, that.signOutTime) &&
                Objects.equals(usageDuration, that.usageDuration) &&
                Objects.equals(status, that.status) &&
                Objects.equals(signInRemark, that.signInRemark) &&
                Objects.equals(signOutRemark, that.signOutRemark) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reservationId, userId, labId, signInTime, signOutTime,
                usageDuration, status, signInRemark, signOutRemark, createdAt, updatedAt);
    }
}