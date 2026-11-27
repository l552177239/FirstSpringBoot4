package com.example.demo.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一返回结果类
 */
@Data
public class Result implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer code; // 状态码
    private String message; // 提示信息
    private Object data;

    /**
     * 成功返回结果
     *
     * @param data 获取的数据
     * @return Result
     */
    public static Result success(Object data) {
        return success(200, "Success", data);
    }

    /**
     * 成功返回 不带结果
     */
    public static Result success() {
        Result result = new Result();
        result.setCode(200);
        result.setMessage("Success");
        return result;
    }

    /**
     * 成功返回结果 自定义状态码和提示信息
     *
     * @param data 获取的数据
     * @return Result
     */
    public static Result success(int code, String message, Object data) {
        Result result = new Result();
        result.setCode(code);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 失败返回 提示信息
     *
     * @param message 提示信息
     * @return Result
     */
    public static Result error(String message) {
        return fail(500, message);
    }
    /**
     * 失败返回  不带结果
     *
     * @return Result
     */
    public static Result error() {
        Result result = new Result();
        result.setCode(500);
        result.setMessage("Error");
        return result;
    }

    /**
     * 失败返回  不带结果
     *
     * @param message 提示信息
     * @return Result
     */
    public static Result fail(String message) {
        return fail(400, message);
    }

    /**
     * 失败返回结果 自定义状态码和提示信息
     *
     * @param code 状态码
     * @param message 提示信息
     * @return Result
     */
    public static Result fail(int code, String message) {
        return fail(code, message, null);
    }

    /**
     * 失败返回结果 自定义状态码、提示信息和数据
     *
     * @param code 状态码
     * @param message 提示信息
     * @param data 数据
     * @return Result
     */
    public static Result fail(int code, String message, Object data) {
        Result result = new Result();
        result.setCode(code);
        result.setMessage(message);
        result.setData(data);
        return result;
    }
}
