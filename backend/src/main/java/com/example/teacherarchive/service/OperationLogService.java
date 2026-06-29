package com.example.teacherarchive.service;

import com.example.teacherarchive.entity.OperationLog;

import java.util.List;

public interface OperationLogService {
    void log(OperationLog log);
    void log(Long userId, String username, String userType, String operation, 
             String module, String description, String ipAddress);
    List<OperationLog> getRecentLogs(int limit);
    List<OperationLog> getUserLogs(Long userId, int limit);
    Integer countByTimeRange(java.time.LocalDateTime startTime);
}