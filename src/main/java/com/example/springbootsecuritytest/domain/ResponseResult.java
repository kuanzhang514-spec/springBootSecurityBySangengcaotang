package com.example.springbootsecuritytest.domain;

import java.io.Serializable;

/**
 * 统一响应结果类
 */
public class ResponseResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 状态码：200 成功，其他失败或异常
     */
    private int code;

    /**
     * 提示信息
     */
    private String message;

    /**
     * 响应数据（泛型）
     */
    private T data;

    // 构造方法私有化，通过静态方法创建对象

    private ResponseResult(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private ResponseResult(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 快捷方法：成功响应（无数据）
     */
    public static <T> ResponseResult<T> success() {
        return new ResponseResult<>(200, "操作成功");
    }

    /**
     * 快捷方法：成功响应（带数据）
     */
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(200, "操作成功", data);
    }

    /**
     * 快捷方法：自定义消息和数据
     */
    public static <T> ResponseResult<T> success(String message, T data) {
        return new ResponseResult<>(200, message, data);
    }

    /**
     * 快捷方法：失败响应
     */
    public static <T> ResponseResult<T> error(int code, String message) {
        return new ResponseResult<>(code, message);
    }

    /**
     * 快捷方法：系统错误
     */
    public static <T> ResponseResult<T> serverError() {
        return new ResponseResult<>(500, "服务器内部错误");
    }

    /**
     * 快捷方法：参数错误
     */
    public static <T> ResponseResult<T> badRequest() {
        return new ResponseResult<>(400, "请求参数错误");
    }

    /**
     * 快捷方法：未授权
     */
    public static <T> ResponseResult<T> unauthorized() {
        return new ResponseResult<>(401, "未授权，请先登录");
    }

    /**
     * 快捷方法：无权限访问
     */
    public static <T> ResponseResult<T> forbidden() {
        return new ResponseResult<>(403, "没有权限访问");
    }

    // Getter and Setter

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}