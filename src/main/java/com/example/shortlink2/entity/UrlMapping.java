package com.example.shortlink2.entity;

public class UrlMapping {
    private Long id;
    private String shortCode;
    private String longUrl;
    private Long createTime;      // ← 注意是 Long
    private Integer visitCount;
    private Long expireTime;      // 可为 null
    private Integer status;

    public UrlMapping() {}

    public UrlMapping(String shortCode, String longUrl) {
        this.shortCode = shortCode;
        this.longUrl = longUrl;
        this.createTime = System.currentTimeMillis();
        this.visitCount = 0;
        this.status = 1;
    }

    // Getter & Setter（必须要有！）
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
    public String getLongUrl() { return longUrl; }
    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }
    public Long getCreateTime() { return createTime; }
    public void setCreateTime(Long createTime) { this.createTime = createTime; }
    public Integer getVisitCount() { return visitCount; }
    public void setVisitCount(Integer visitCount) { this.visitCount = visitCount; }
    public Long getExpireTime() { return expireTime; }
    public void setExpireTime(Long expireTime) { this.expireTime = expireTime; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}