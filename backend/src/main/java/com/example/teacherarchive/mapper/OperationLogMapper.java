package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.OperationLog;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface OperationLogMapper {
    
    @Insert("INSERT INTO operation_log (user_id, username, user_type, operation, module, description, ip_address, create_time) " +
            "VALUES (#{userId}, #{username}, #{userType}, #{operation}, #{module}, #{description}, #{ipAddress}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(OperationLog log);
    
    @Select("SELECT * FROM operation_log ORDER BY create_time DESC LIMIT #{limit}")
    List<OperationLog> findRecentLogs(int limit);
    
    @Select("SELECT * FROM operation_log WHERE user_id = #{userId} ORDER BY create_time DESC LIMIT #{limit}")
    List<OperationLog> findLogsByUserId(Long userId, int limit);
    
    @Select("SELECT COUNT(*) FROM operation_log WHERE create_time >= #{startTime}")
    Integer countByTimeRange(LocalDateTime startTime);
}