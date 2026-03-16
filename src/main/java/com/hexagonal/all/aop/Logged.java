package com.hexagonal.all.aop;

import io.micronaut.aop.Around;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Around
@Retention(RUNTIME)
@Target({METHOD})
public @interface Logged {
}