package com.huaZhao.infrastructure.lock;

import com.huaZhao.common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

@Slf4j
public class RedisDistributedLock {

    private final RedissonClient redissonClient;

    public RedisDistributedLock(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    public <T> T executeWithLock(String lockKey, long waitTime, Supplier<T> supplier) {
        RLock lock = redissonClient.getLock(lockKey);
        boolean acquired = false;
        try {
            acquired = lock.tryLock(waitTime, TimeUnit.SECONDS);
            if (!acquired) {
                log.warn("[DistributedLock] 获取锁失败 lockKey={}", lockKey);
                throw new BusinessException("系统繁忙，请稍后重试");
            }
            log.debug("[DistributedLock] 获取锁成功 lockKey={}", lockKey);
            return supplier.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new BusinessException("获取锁被中断", e);
        } finally {
            if (acquired && lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.debug("[DistributedLock] 释放锁 lockKey={}", lockKey);
            }
        }
    }

    public void executeWithLock(String lockKey, long waitTime, Runnable runnable) {
        executeWithLock(lockKey, waitTime, () -> {
            runnable.run();
            return null;
        });
    }
}