package com.mt.demo.utils;

import cn.hutool.core.util.StrUtil;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;

import java.util.Collection;
import java.util.List;

/**
 * @Author create by eason on 2018年5月21日
 */
@Slf4j
public class ParamUtil {

    private static final List<String> NONE_STR_LIST = Lists.newArrayList("null", "unknown", "undefined");

    /**
     * 参数不能都为空
     */
    public static void nonAllNull(String... params) {
        if (params == null) {

        }
        for (String param : params) {
            if (StrUtil.isNotBlank(param)) {
                return;
            }
        }

    }

    /**
     * 参数不能为空
     */
    public static void nonNull(Object... params) {
        if (params == null) {
            return;
        }
        for (Object param : params) {
            if (param instanceof String) {
                nonNull((String) param);
            } else if (param instanceof Collection) {
                if (null == param || ((Collection) param).isEmpty()) {
                    nonNull((Collection) param);
                }
            } else {
                nonNull(param);
            }
        }
    }

    /**
     * 参数不能为空
     */
    public static void nonNull(String param) {
        if (StrUtil.isBlank(param) || NONE_STR_LIST.contains(param)) {

        }
    }

    /**
     * 参数不能为空
     */
    public static void nonNull(Collection<?> param) {
        if (param == null || param.isEmpty()) {

        }
    }

    /**
     * 参数不能为空
     */
    public static void nonNull(Object param) {
        if (param == null) {

        }
    }

}