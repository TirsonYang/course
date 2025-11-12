package org.example.service.serviceImpl;

import org.example.mapper.StudentMapper;
import org.example.pojo.entity.StudentEntity;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper mapper;

    public List<StudentEntity> list() {
        return mapper.list();
    }

    @Override
    public StudentEntity getById(Integer id) {
        return mapper.getById(id);
    }

    @Override
    public void insert(StudentEntity entity) {
        mapper.insert(entity);
    }

    @Override
    public void update(StudentEntity entity) {
        mapper.update(entity);
    }

    @Override
    public void delete(Integer id) {
        mapper.delete(id);
    }
}
