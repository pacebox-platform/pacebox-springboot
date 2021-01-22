package tech.mhuang.pacebox.springboot.core.aop.demo;

import tech.mhuang.pacebox.springboot.core.aop.advice.BeforeAdvice;

import java.lang.reflect.Method;

/**
 * @author yuanhang.huang
 * @version 1.0.0
 * @date 2021/1/14 10:24
 */
public class BeforeAdviceImpl implements BeforeAdvice {

    void test() {
        System.out.println("test===========");
    }

    @Override
    public void before(Method method, Object[] args, Object target) throws Throwable {
        System.out.println("============BeforeAdvice===============");
    }
}
