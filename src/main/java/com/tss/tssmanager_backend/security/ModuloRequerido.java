package com.tss.tssmanager_backend.security;

import com.tss.tssmanager_backend.enums.ModuloEnum;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ModuloRequerido {
    ModuloEnum value();
}