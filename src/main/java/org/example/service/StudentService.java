package org.example.service;

import org.example.pojo.entity.StudentEntity;

import java.util.List;

public interface StudentService {
    List<StudentEntity> list();

    StudentEntity getById(Integer id);

    void insert(StudentEntity entity);

    void update(StudentEntity entity);

    void delete(Integer id);
}
