package com.mt.demo.aop;

import java.lang.annotation.*;

/**
 * @Description TODO
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited
public @interface ShardingSelect {
}
