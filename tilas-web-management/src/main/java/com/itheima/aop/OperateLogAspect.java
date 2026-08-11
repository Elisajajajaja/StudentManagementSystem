package com.itheima.aop;


import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
@Slf4j
@Aspect
@Component
public class OperateLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    /**
     * 切点：只拦截增删改操作
     * 规则：方法上带有 @LogOperation 注解
     *       或者方法名以 add / save / insert / update / delete / remove 开头
     */
    @Pointcut("@annotation(com.itheima.anno.LogOperation) || " +
            "execution(* com.itheima.controller..*.add*(..)) || " +
            "execution(* com.itheima.controller..*.save*(..)) || " +
            "execution(* com.itheima.controller..*.insert*(..)) || " +
            "execution(* com.itheima.controller..*.update*(..)) || " +
            "execution(* com.itheima.controller..*.delete*(..)) || " +
            "execution(* com.itheima.controller..*.remove*(..))")
    public void logPointcut() {}

    @Around("logPointcut()")
    public Object aroundLog(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        // 执行目标方法
        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long costTime = endTime - startTime;

        // 获取方法信息
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = signature.getName();
        String methodParams = Arrays.toString(joinPoint.getArgs());

        // 构建日志对象
        OperateLog olog = new OperateLog();
        olog.setOperateEmpId(getCurrentEmpId());     // 从上下文中获取当前操作员ID
        olog.setOperateTime(LocalDateTime.now());
        olog.setClassName(className);
        olog.setMethodName(methodName);
        olog.setMethodParams(methodParams);
        olog.setReturnValue(result != null ? result.toString() : "null");
        olog.setCostTime(costTime);

        // 异步保存日志（推荐），避免影响主业务
        operateLogMapper.insert(olog);
        log.info("记录操作日志：{}",olog);

        return result;
    }

    /**
     * 获取当前操作员ID
     * 这里根据你的实际情况修改：
     * - 如果用了 Spring Security，从 SecurityContext 获取
     * - 如果用了 Shiro，从 Subject 获取
     * - 如果是从 Token 解析，从 Request 的 Header 里取
     */
    private Integer getCurrentEmpId() {
        // TODO: 替换为你的实际逻辑
        // 示例：从 ThreadLocal 或 请求头中获取
        return 1; // 临时返回一个固定值
    }
}