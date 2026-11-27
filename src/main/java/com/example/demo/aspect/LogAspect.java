// aspect AOP面向切面编程在spring中用于日志的打印，日志的记录，权限的校验，事务的管理等
package com.example.demo.aspect;

import com.example.demo.common.Result;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LogAspect {
    @Before("execution(* com.example.demo.controller.*.*(..))")
    public void before() {
        System.out.println("开始打印日志");
    }

    @Around("execution(* com.example.demo.controller.*.*(..))")
    public Result around(ProceedingJoinPoint joinPoint) {
        System.out.println("环绕 执行前");
        try {
            Result result =(Result) joinPoint.proceed();
            System.out.println("环绕 执行后");
            return result;
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    @After("execution(* com.example.demo.controller.*.*(..))")
    public void after() {
        System.out.println("结束打印日志");
    }
}
