package com.example.shortlink2.entity;

public class UrlMapping {
    private String shortCode;    // 短码，比如 "abc123"
    private String longUrl;      // 长链接
    private Long createTime;     // 创建时间戳

    // 构造方法（必须要有！）
    public UrlMapping() {}

    public UrlMapping(String shortCode, String longUrl) {
        this.shortCode = shortCode;
        this.longUrl = longUrl;
        this.createTime = System.currentTimeMillis();
    }

    // Getter 和 Setter（IDEA可以自动生成！）
    // 快捷键：Alt + Insert → Getter and Setter
    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
    public String getLongUrl() { return longUrl; }
    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }
    public Long getCreateTime() { return createTime; }
    public void setCreateTime(Long createTime) { this.createTime = createTime; }
}