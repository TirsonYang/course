package org.example.controller;

import org.example.pojo.dto.StudentDTO;
import org.example.pojo.entity.StudentEntity;
import org.example.pojo.vo.StudentVO;
import org.example.result.Result;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService service;


    @GetMapping("/students")
    public Result<List<StudentEntity>> list(){
        List<StudentEntity> list=service.list();
        return Result.success(list);
    }

    @GetMapping("/students/{id}")
    public Result<StudentEntity> getById(@PathVariable Integer id){
        StudentEntity entity = service.getById(id);
        return Result.success(entity);
    }

    @PostMapping("/students")
    public Result insert(@RequestBody StudentEntity entity){
        service.insert(entity);
        return Result.success();
    }

    @PutMapping("/students")
    public Result update(@RequestBody StudentEntity entity){
        service.update(entity);
        return Result.success();
    }

    @DeleteMapping("/students/{id}")
    public Result delete(@PathVariable Integer id){
        service.delete(id);
        return Result.success();
    }

}
