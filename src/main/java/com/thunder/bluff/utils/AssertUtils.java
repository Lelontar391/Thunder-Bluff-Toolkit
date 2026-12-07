package com.thunder.bluff.utils;

import org.apache.commons.lang3.StringUtils;
import org.springframework.lang.Nullable;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * <b><code>Assert</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/10/16 8:30 AM.
 *
 * @author zhennan.Xu
 * @since TerryXu-Tools
 */
public class AssertUtils {

    /**
     * 断言，必须不能为 null
     */
    public static <T> T requireNotNull(T obj) {
        return Objects.requireNonNull(obj);
    }

    /**
     * 断言，必须不能为 null
     */
    public static <T> T requireNotNull(T obj, String message) {
        return Objects.requireNonNull(obj, message);
    }

    /**
     * 断言，必须不能为 null
     */
    public static <T> T requireNotNull(T obj, Supplier<String> messageSupplier) {
        return Objects.requireNonNull(obj, messageSupplier);
    }

    /**
     * 判断对象是否为null
     */
    public static boolean isNull(@Nullable Object obj) {
        return Objects.isNull(obj);
    }

    /**
     * 判断对象是否 not null
     * <p>
     * This method exists to be used as a
     * {@link java.util.function.Predicate}, {@code filter($::notNull)}
     * </p>
     *
     * @param obj a reference to be checked against {@code null}
     * @return {@code true} if the provided reference is non-{@code null}
     * otherwise {@code false}
     * @see java.util.function.Predicate
     */
    public static boolean notNull(@Nullable Object obj) {
        return Objects.nonNull(obj);
    }

    public static void greaterZero(Integer rowNum, String errorInfo) {
        if (rowNum <= 0) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void greaterEqualsZero(Integer rowNum, String errorInfo) {
        if (rowNum < 0) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void lessZero(Integer rowNum, String errorInfo) {
        if (rowNum >= 0) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void lessEqualsZero(Integer rowNum, String errorInfo) {
        if (rowNum > 0) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void equals(Object a, Object b, String errorInfo) {
        if (!a.equals(b)) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void notEquals(Object a, Object b, String errorInfo) {
        if (a.equals(b)) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void isBlank(String str, String errorInfo) {
        if (StringUtils.isNotBlank(str)) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void notBlank(String str, String errorInfo) {
        if (StringUtils.isBlank(str)) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void notEmpty(List list, String errorInfo) {
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException(errorInfo);
        }
    }

    public static void isTrue(boolean b, String errorInfo) {
        if (!b) {
            throw new RuntimeException(errorInfo);
        }
    }
}
