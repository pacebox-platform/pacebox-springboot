package tech.mhuang.pacebox.springboot.core.aop.demo;

import tech.mhuang.pacebox.springboot.core.aop.advice.AfterAdvice;

import java.lang.reflect.Method;

/**
 * @author yuanhang.huang
 * @version 1.0.0
 * @date 2021/1/21 17:40
 */
public class AfterAdviceImpl implements AfterAdvice {
    @Override
    public void afterReturning(Object returnValue, Method method, Object[] args, Object target) throws Throwable {
        System.out.println("==================AfterAdvice======================");
    }
}
