package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.pojo.dto.StudentDTO;
import org.example.pojo.entity.StudentEntity;
import org.example.pojo.vo.StudentVO;

import java.util.List;

@Mapper
public interface StudentMapper {
    List<StudentEntity> list();

    StudentEntity getById(Integer id);

    void insert(StudentEntity entity);

    void update(StudentEntity entity);

    void delete(Integer id);
}
