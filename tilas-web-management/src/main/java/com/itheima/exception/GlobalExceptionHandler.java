package com.itheima.exception;

import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

/**
 * 全局异常处理器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ==================== 业务异常 ====================

    /**
     * 自定义业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result handleBusinessException(BusinessException e) {
        log.warn("业务异常：{}", e.getMessage());
        return Result.error(e.getMessage());
    }

    // ==================== 参数校验异常 ====================

    /**
     * 请求体参数校验失败（@Valid / @Validated）
     */
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public Result handleMethodArgumentNotValid(org.springframework.web.bind.MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors()
                .stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .reduce((a, b) -> a + "; " + b)
                .orElse("参数校验失败");
        log.warn("参数校验失败：{}", msg);
        return Result.error(msg);
    }

    /**
     * 请求参数绑定/类型转换失败
     */
    @ExceptionHandler(org.springframework.validation.BindException.class)
    public Result handleBindException(org.springframework.validation.BindException e) {
        String msg = e.getBindingResult().getFieldErrors()
                .stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .reduce((a, b) -> a + "; " + b)
                .orElse("参数绑定失败");
        log.warn("参数绑定失败：{}", msg);
        return Result.error(msg);
    }

    /**
     * 请求体解析失败（JSON 格式错误等）
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result handleHttpMessageNotReadable(HttpMessageNotReadableException e) {
        log.warn("请求体解析失败：{}", e.getMessage());
        return Result.error("请求数据格式有误，请检查 JSON 格式");
    }

    /**
     * 缺少必需的请求参数
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public Result handleMissingParam(MissingServletRequestParameterException e) {
        log.warn("缺少必需参数：{}", e.getParameterName());
        return Result.error("缺少必需的请求参数：" + e.getParameterName());
    }

    // ==================== HTTP 方法异常 ====================

    /**
     * 请求方式错误（GET / POST / PUT / DELETE）
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Result handleMethodNotSupported(HttpRequestMethodNotSupportedException e) {
        log.warn("不支持的请求方式：{}", e.getMethod());
        return Result.error("请求方式 " + e.getMethod() + " 不被支持");
    }

    // ==================== 数据库异常 ====================

    /**
     * 主键/唯一键冲突
     */
    @ExceptionHandler(DuplicateKeyException.class)
    public Result handleDuplicateKey(DuplicateKeyException e) {
        log.warn("数据重复：{}", e.getMessage());
        String msg = e.getMessage();
        int i = msg.indexOf("Duplicate entry");
        String errMsg =  msg.substring(0, i);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2] + "已存在，请勿重复提交");
    }

    /**
     * 数据完整性约束异常（外键约束、非空约束等）
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Result handleDataIntegrityViolation(DataIntegrityViolationException e) {
        log.warn("数据完整性约束异常：{}", e.getMessage());
        return Result.error("操作违反数据约束，请检查数据是否被引用或必填项是否为空");
    }

    // ==================== 文件上传异常 ====================

    /**
     * 文件上传大小超限
     */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public Result handleMaxUploadSize(MaxUploadSizeExceededException e) {
        log.warn("上传文件大小超限：{}", e.getMessage());
        return Result.error("上传文件大小超出限制（最大 10MB）");
    }

    // ==================== 兜底异常 ====================

    /**
     * 其他未预料到的异常
     */
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        log.error("系统异常", e);
        return Result.error("服务器内部错误，请联系管理员");
    }

}
