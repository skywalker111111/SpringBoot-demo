package com.ittao.demo_6_2.common;

import com.sun.net.httpserver.Authenticator;
import lombok.Data;

import java.io.Serializable;

@Data
public class Result implements Serializable {
    private static final long serialVersionUID = 1L;

    private String code;
    private String message;
    private Object data;

    /**
     * 直接返回成功结果
     * @param data 获取的数据
     * @return
     */
    public static Result success(Object data) {
        return success("200", "操作成功", data);
    }

    /**
     * 自定义返回成功结果
     * @param code 状态码
     * @param message 提示信息
     * @param data 获取的数据
     * @return
     */
    public static Result success(String code, String message, Object data) {
        Result result = new Result();
        result.setCode(code);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 不带结果直接返回成功
     * @return
     */
    public static Result success(){
        Result result = new Result();
        result.setCode("200");
        result.setMessage("操作成功");
        return result;
    }

    /**
     * 直接返回失败信息
     * @return
     */
    public static Result error(){
        return error("400", "操作失败",null);
    }

    /**
     * 自定义返回失败信息
     * @param code 状态码
     * @param message 提示信息
     * @param data 获取的数据
     * @return
     */
    public static Result error(String code, String message, Object data) {
        Result result = new Result();
        result.setCode(code);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 带参数返回失败信息
     * @param message 提示信息
     * @return
     */
    public static Result error(String message){
        return error("400", message, null);
    }
}
