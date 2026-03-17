package com.hexagonal.all.junit.fakecache;

import com.hexagonal.all.domain.ports.ProductCachePort;

public class FakeCacheTest implements ProductCachePort {

    public String key;
    Object value;
    long ttl;

    @Override
    public <T> void set(String key, T value, long ttlSeconds) {
        this.key = key;
        this.value = value;
        this.ttl = ttlSeconds;

    }

    @Override
    public <T> T get(String key, Class<T> type) {
        return null;
    }

    @Override
    public void delete(String key) {

    }

    @Override
    public boolean exists(String key) {
        return false;
    }

    @Override
    public Long increment(String key, long ttlSeconds) {
        return 0L;
    }

    @Override
    public boolean tryLock(String key, long ttlMillis) {
        return false;
    }

    @Override
    public void releaseLock(String key) {

    }
}
