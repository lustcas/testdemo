package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.entity.TeacherCollection;
import com.example.teacherarchive.mapper.TeacherCollectionMapper;
import com.example.teacherarchive.service.TeacherCollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherCollectionServiceImpl implements TeacherCollectionService {

    @Autowired
    private TeacherCollectionMapper collectionMapper;

    @Override
    public void add(Long userId, Long teacherId) {
        if (isCollected(userId, teacherId)) {
            throw new RuntimeException("已收藏该教师");
        }
        TeacherCollection collection = new TeacherCollection();
        collection.setUserId(userId);
        collection.setTeacherId(teacherId);
        collectionMapper.insert(collection);
    }

    @Override
    public void remove(Long userId, Long teacherId) {
        if (!isCollected(userId, teacherId)) {
            throw new RuntimeException("未收藏该教师");
        }
        collectionMapper.delete(userId, teacherId);
    }

    @Override
    public boolean isCollected(Long userId, Long teacherId) {
        return collectionMapper.findByUserIdAndTeacherId(userId, teacherId) != null;
    }

    @Override
    public List<TeacherCollection> findByUserId(Long userId) {
        return collectionMapper.findByUserId(userId);
    }
}
