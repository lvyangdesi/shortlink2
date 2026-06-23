package com.example.shortlink2.mapper;

import com.example.shortlink2.entity.UrlMapping;
import org.apache.ibatis.annotations.*;

@Mapper
public interface ShortUrlMapper {

    @Insert("INSERT INTO short_url (short_code, long_url, create_time, visit_count, status) " +
            "VALUES (#{shortCode}, #{longUrl}, #{createTime}, #{visitCount}, #{status})")
    int insert(UrlMapping mapping);

    @Select("SELECT * FROM short_url WHERE short_code = #{shortCode}")
    UrlMapping findByShortCode(@Param("shortCode") String shortCode);
}