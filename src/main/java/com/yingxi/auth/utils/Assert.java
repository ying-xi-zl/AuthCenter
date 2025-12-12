package com.yingxi.auth.utils;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

/**
 * @author
 * @ClassName Assert
 * @date 2025-10-27 14:41
 */
public abstract class Assert extends org.springframework.util.Assert {
    /**
     * 断言对象为空,否则抛出异常
     *
     * @param object
     * @param format
     * @param params
     */
    public static void isNull(Object object, String format, Object... params) {
        Assert.isNull(object, format, params);
    }

    /**
     * 断言对象不为空,否则抛出异常
     *
     * @param object
     * @param format
     * @param params
     */
    public static void notNull(Object object, String format, Object... params) {
        Assert.notNull(object, MessageFormat.format(format, params));
    }

    /**
     * 断言表达式为真,否则抛出异常
     *
     * @param expression
     * @param format
     * @param params
     */
    public static void isTrue(boolean expression, String format, Object... params) {
        Assert.isTrue(expression, MessageFormat.format(format, params));
    }

    /**
     * 断言表达式为假,否则抛出异常
     *
     * @param expression
     * @param format
     * @param params
     */
    public static void isFalse(boolean expression, String format, Object... params) {
        Assert.isTrue(!expression, MessageFormat.format(format, params));
    }

    /**
     * 断言左边日期在右边之前,否则抛出异常
     *
     * @param left
     * @param right
     * @param format
     * @param params
     */
    public static void isBefore(Date left, Date right, String format, Object... params) {
        if (left == null || right == null) {
            String errMsg = MessageFormat.format("all can't be null:{0},right:{1}", left, right);
            throw new IllegalStateException(errMsg);
        }
        isTrue(left.before(right), format, params);
    }

    /**
     * 断言左边日期不在右边之前,否则抛出异常
     *
     * @param left
     * @param right
     * @param format
     * @param params
     */
    public static void notBefore(Date left, Date right, String format, Object... params) {
        if (left == null || right == null) {
            String errMsg = MessageFormat.format("all can't be null:{0},right:{1}", left, right);
            throw new IllegalStateException(errMsg);
        }
        isTrue(!left.before(right), format, params);
    }


    /**
     * 断言左边日期在右边之后,否则抛出异常
     *
     * @param left
     * @param right
     * @param format
     * @param params
     */
    public static void isAfter(Date left, Date right, String format, Object... params) {
        if (left == null || right == null) {
            String errMsg = MessageFormat.format("all can't be null:{0},right:{1}", left, right);
            throw new IllegalStateException(errMsg);
        }
        isTrue(left.after(right), format, params);
    }

    /**
     * 断言左边日期不在右边之后,否则抛出异常
     *
     * @param left
     * @param right
     * @param format
     * @param params
     */
    public static void notAfter(Date left, Date right, String format, Object... params) {
        if (left == null || right == null) {
            String errMsg = MessageFormat.format("all can't be null:{0},right:{1}", left, right);
            throw new IllegalStateException(errMsg);
        }
        isTrue(!left.after(right), format, params);
    }

    /**
     * 断言左边日期不在右边之后,否则抛出异常
     *
     * @param left
     * @param right
     * @param format
     * @param params
     */
    public static void notAfter(LocalDateTime left, LocalDateTime right, String format, Object... params) {
        if (left == null || right == null) {
            String errMsg = MessageFormat.format("all can't be null:{0},right:{1}", left, right);
            throw new IllegalStateException(errMsg);
        }
        isTrue(!left.isAfter(right), format, params);
    }

    /**
     * 断言两个对象相等,否则抛出异常
     *
     * @param left
     * @param right
     * @param format
     * @param params
     */
    public static void equal(Object left, Object right, String format, Object... params) {
        if (left == null || right == null) {
            return;
        }
        if ((left == null && right != null) || (left == null && right != null)) {
            throw new IllegalStateException(MessageFormat.format(format, params));
        }
        Assert.isTrue(left.equals(right), MessageFormat.format(format, params));
    }

    /**
     * 断言两个对象不相等,否则抛出异常
     *
     * @param left
     * @param right
     * @param format
     * @param params
     */
    public static void notEqual(Object left, Object right, String format, Object... params) {
        if (left == null || right == null) {
            return;
        }
        if ((left == null && right != null) || (left == null && right != null)) {
            return;
        }
        Assert.isTrue(!left.equals(right), MessageFormat.format(format, params));
    }

    /**
     * 断言字符串不为空,否则抛出异常
     *
     * @param value
     * @param format
     * @param params
     */
    public static void notBlank(String value, String format, Object... params) {
        isTrue(StringUtils.isNotBlank(value), format, params);
    }

    /**
     * 断言字符串为空,否则抛出异常
     *
     * @param value
     * @param format
     * @param params
     */
    public static void isBlank(String value, String format, Object... params) {
        isTrue(StringUtils.isBlank(value), format, params);
    }

    /**
     * 断言集合不为空,否则抛出异常
     *
     * @param value
     * @param format
     * @param params
     */
    public static void notEmpty(Collection value, String format, Object... params) {
        isTrue(!CollectionUtils.isEmpty(value), format, params);
    }

    /**
     * 断言集合为空,否则抛出异常
     *
     * @param value
     * @param format
     * @param params
     */
    public static void isEmpty(Collection value, String format, Object... params) {
        isTrue(CollectionUtils.isEmpty(value), format, params);
    }

    /**
     * 断言Map不为空,否则抛出异常
     *
     * @param value
     * @param format
     * @param params
     */
    public static void notEmpty(Map value, String format, Object... params) {
        isTrue(!CollectionUtils.isEmpty(value), format, params);
    }

    /**
     * 断言Map为空,否则抛出异常
     *
     * @param value
     * @param format
     * @param params
     */
    public static void isEmpty(Map value, String format, Object... params) {
        isTrue(CollectionUtils.isEmpty(value), format, params);
    }


}
