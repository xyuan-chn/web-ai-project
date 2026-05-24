package com.xyuan.pojo;

import lombok.Data;

/**
 * 后端统一返回结果
 */
@Data
public class Result {

    private Integer code; // 编码：1成功，0为失败
    private String msg;   // 错误信息
    private Object data;   // 数据

    // 无参构造
    public Result() {
    }

    /**
     * 响应成功（无返回数据）
     */
    public static Result success() {
        Result result = new Result();
        result.code = 1;
        result.msg = "success";
        return result;
    }

    /**
     * 响应成功（带返回数据）
     * @param object 返回的数据
     */
    public static Result success(Object object) {
        Result result = new Result();
        result.data = object;
        result.code = 1;
        result.msg = "success";
        return result;
    }

    /**
     * 响应失败
     * @param msg 错误信息
     */
    public static Result error(String msg) {
        Result result = new Result();
        result.code = 0;
        result.msg = msg;
        return result;
    }
}