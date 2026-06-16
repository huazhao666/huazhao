package com.huaZhao.infrastructure.service;

import com.huaZhao.infrastructure.lock.RedisDistributedLock;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 订单服务 - Redis 分布式锁使用示例
 *
 * 演示：在创建订单时使用分布式锁防止重复下单
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final RedisDistributedLock redisDistributedLock;

    /**
     * 创建订单 - 使用分布式锁防止并发重复创建
     */
    public String createOrder(Long userId, Long productId) {
        String lockKey = "order:create:" + userId + ":" + productId;

        return redisDistributedLock.executeWithLock(lockKey, 10, () -> {
            // 1. 检查库存
            log.info("[OrderService] 检查库存 userId={} productId={}", userId, productId);

            // 2. 扣减库存（模拟）
            // inventoryService.deduct(productId);

            // 3. 创建订单（模拟）
            String orderId = "ORD" + System.currentTimeMillis();
            log.info("[OrderService] 创建订单成功 orderId={}", orderId);

            return orderId;
        });
    }

    /**
     * 取消订单 - 使用分布式锁
     */
    public void cancelOrder(String orderId) {
        String lockKey = "order:cancel:" + orderId;

        redisDistributedLock.executeWithLock(lockKey, 5, () -> {
            log.info("[OrderService] 取消订单 orderId={}", orderId);

            // 1. 更新订单状态
            // orderRepository.updateStatus(orderId, OrderStatus.CANCELLED);

            // 2. 恢复库存
            // inventoryService.restore(orderId);

            log.info("[OrderService] 订单已取消 orderId={}", orderId);
        });
    }
}