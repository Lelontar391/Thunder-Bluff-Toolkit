package com.thunder.bluff.cache;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;

/**
 * <b><code>AbstractGuavaCache</code></b>
 * <p/>
 * Description
 * <p/>
 * <b>Creation Time:</b> 2022/11/11 11:45 PM.
 *
 * @author zhennan.Xu
 * @since Thunder-Bluff-Toolkit
 */
@Slf4j
public abstract class AbstractGuavaCache<K, V> implements IGuavaCache<K, V> {
    protected Cache<K, V> cache = null;

    @Getter
    protected boolean destroyed = false;

    @Override
    public void init(int maxSize, int ttl, int concurrencyLevel) {
        init(maxSize, ttl, concurrencyLevel, false, TimeUnit.MINUTES);
    }

    @Override
    public void init(int maxSize, int ttl, int concurrencyLevel, boolean isExpireAfterWrite, TimeUnit ttlUnit) {
        if (isExpireAfterWrite) {
            cache = CacheBuilder.newBuilder()
                .maximumSize(maxSize)
                .expireAfterWrite(ttl, ttlUnit) //TTL
                .concurrencyLevel(concurrencyLevel)
                .recordStats() // enable statistic
                .build();
        } else {
            cache = CacheBuilder.newBuilder()
                .maximumSize(maxSize)
                .expireAfterAccess(ttl, ttlUnit) //TTL
                .concurrencyLevel(concurrencyLevel)
                .recordStats() // enable statistic
                .build();
        }
        destroyed = false;

        if (log.isInfoEnabled()) {
            log.info("init cache with max size: " + maxSize + ", ttl: " + ttl + " " + ttlUnit
                + ", isExpireAfterWrite: " + isExpireAfterWrite + ", concurrencyLevel: " + concurrencyLevel);
        }
    }

    @Override
    public V get(Object key) {
        if (destroyed) {
            throw new RuntimeException("cache already destroyed");
        }

        if (key == null) {
            log.error("invalid param! key is null!");
            return null;
        }

        try {
            return cache.getIfPresent(key);
        } catch (Exception e) {
            log.warn("failure to get cache data, key: " + key.toString(), e);
            return null;
        }
    }

    @Override
    public boolean remove(Object key) {
        if (destroyed) {
            throw new RuntimeException("cache already destroyed");
        }

        if (key == null) {
            log.error("invalid param! key is null!");
            return false;
        }

        try {
            cache.invalidate(key);
            return true;
        } catch (Exception e) {
            log.warn("failure to remove data for key: " + key.toString(), e);
            return false;
        }
    }

    @Override
    public long size() {
        if (destroyed) {
            throw new RuntimeException("cache already destroyed");
        }

        return cache.size();
    }

    @Override
    public ConcurrentMap<K, V> asMap() {
        if (destroyed) {
            throw new RuntimeException("cache already destroyed");
        }

        return cache.asMap();
    }

    @Override
    public boolean clean() {
        if (destroyed) {
            throw new RuntimeException("cache already destroyed");
        }

        cache.invalidateAll();
        return true;
    }

    @Override
    public void destroy() {
        if (destroyed) {
            if (log.isInfoEnabled()) {
                log.info("cache already destroyed!");
            }
            return;
        }

        if (log.isInfoEnabled()) {
            log.info("before destroy, cache size: " + cache.size() + ", stats: " + cache.stats());
        }

        cache.cleanUp();
        cache = null;

        destroyed = true;
    }
}
