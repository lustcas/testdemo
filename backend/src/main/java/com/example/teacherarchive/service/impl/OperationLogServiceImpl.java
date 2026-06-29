package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.entity.OperationLog;
import com.example.teacherarchive.mapper.OperationLogMapper;
import com.example.teacherarchive.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OperationLogServiceImpl implements OperationLogService {

    @Autowired
    private OperationLogMapper operationLogMapper;

    @Override
    public void log(OperationLog log) {
        if (log.getCreateTime() == null) {
            log.setCreateTime(LocalDateTime.now());
        }
        operationLogMapper.insert(log);
    }

    @Override
    public void log(Long userId, String username, String userType, String operation, 
                     String module, String description, String ipAddress) {
        OperationLog log = new OperationLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setUserType(userType);
        log.setOperation(operation);
        log.setModule(module);
        log.setDescription(description);
        log.setIpAddress(ipAddress);
        log.setCreateTime(LocalDateTime.now());
        operationLogMapper.insert(log);
    }

    @Override
    public List<OperationLog> getRecentLogs(int limit) {
        return operationLogMapper.findRecentLogs(limit);
    }

    @Override
    public List<OperationLog> getUserLogs(Long userId, int limit) {
        return operationLogMapper.findLogsByUserId(userId, limit);
    }

    @Override
    public Integer countByTimeRange(LocalDateTime startTime) {
        return operationLogMapper.countByTimeRange(startTime);
    }
}