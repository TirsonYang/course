package org.example.result;

import lombok.Data;

@Data
public class Result<T> {

    private String code;

    private T data;

    private String msg;

    public static <T> Result<T> success(){
        Result<T> result = new Result<>();
        result.setCode("200");
        return result;
    }

    public static <T> Result<T> success(T data){
        Result<T> result = new Result<>();
        result.setCode("200");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> error(){
        Result<T> result = new Result<>();
        result.setCode("000");
        return result;
    }


}
