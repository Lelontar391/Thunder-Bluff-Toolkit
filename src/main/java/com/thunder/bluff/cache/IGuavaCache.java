package com.thunder.bluff.cache;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;

/**
 * <b><code>IGuavaCache</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/11/11 11:44 PM.
 *
 * @author zhennan.Xu
 * @since Thunder-Bluff-Toolkit
 */
public interface IGuavaCache<K, V> {

    /**
     * 初始化 cache。ttl 按照按访问超时
     *
     * @param maxSize          最大容量
     * @param ttl              存活时间，默认分钟级
     * @param concurrencyLevel 并发度
     */
    void init(int maxSize, int ttl, int concurrencyLevel);

    /**
     * 初始化 cache
     *
     * @param maxSize            最大容量
     * @param ttl                存活时间
     * @param concurrencyLevel   并发度
     * @param isExpireAfterWrite ttl是否按写入超时
     * @param ttlUnit            存活时间的单位
     */
    void init(int maxSize, int ttl, int concurrencyLevel, boolean isExpireAfterWrite, TimeUnit ttlUnit);

    V get(Object key);

    boolean put(Object key, V value);

    boolean remove(Object key);

    long size();

    ConcurrentMap<K, V> asMap();

    /**
     * 清除缓存数据
     *
     * @return
     */
    boolean clean();

    void destroy();
}
