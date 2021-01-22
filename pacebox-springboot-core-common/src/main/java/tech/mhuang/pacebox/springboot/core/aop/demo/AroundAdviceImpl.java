package tech.mhuang.pacebox.springboot.core.aop.demo;

import org.aopalliance.intercept.MethodInvocation;
import tech.mhuang.pacebox.springboot.core.aop.advice.AroundAdvice;

/**
 * @author yuanhang.huang
 * @version 1.0.0
 * @date 2021/1/21 17:41
 */
public class AroundAdviceImpl implements AroundAdvice {
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {

        System.out.println("==================AroundAdvice Before=====================");
        Object proceed = invocation.proceed();
        System.out.println("==================AroundAdvice After=====================");
        return proceed;
    }
}
