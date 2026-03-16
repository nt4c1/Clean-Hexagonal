package com.hexagonal.all.aop;

import io.micronaut.aop.InterceptorBean;
import io.micronaut.aop.MethodInterceptor;
import io.micronaut.aop.MethodInvocationContext;

@InterceptorBean(Logged.class)
public class LoggingInterceptor implements MethodInterceptor<Object,Object> {

    @Override
    public Object intercept(MethodInvocationContext<Object,Object> context) {

        System.out.println("Entering " + context.getMethodName());

        Object result = context.proceed();

        System.out.println("Leaving " + context.getMethodName());

        return result;
    }
}