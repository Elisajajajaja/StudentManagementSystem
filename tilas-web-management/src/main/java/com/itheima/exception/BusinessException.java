package com.itheima.exception;

import lombok.Getter;

/**
 * 自定义业务异常
 * 用于业务层主动抛出，由全局异常处理器统一捕获并返回友好提示
 */
@Getter
public class BusinessException extends RuntimeException {

    private final Integer code;

    public BusinessException(String message) {
        super(message);
        this.code = 0;
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

}
