package com.huaZhao.infrastructure.mq.consumer;

import com.alibaba.fastjson2.JSON;
import com.huaZhao.infrastructure.config.KafkaConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

/**
 * 用户事件消费者 - Kafka 消费者示例
 */
@Slf4j
@Component
public class UserConsumer {

    @KafkaListener(topics = KafkaConfig.TOPIC_USER_CHANGE, groupId = "${spring.kafka.consumer.group-id}",
            concurrency = "3")
    public void onUserChangeEvent(ConsumerRecord<String, String> record, Acknowledgment acknowledgment) {
        try {
            String message = record.value();
            log.info("[KafkaConsumer] 收到消息 topic={} partition={} offset={} key={} value={}",
                    record.topic(), record.partition(), record.offset(), record.key(), message);

            // 解析事件消息
            UserEventMessage event = JSON.parseObject(message, UserEventMessage.class);
            if (event == null) {
                log.warn("[KafkaConsumer] 消息解析为空");
                acknowledgment.acknowledge();
                return;
            }

            switch (event.eventType()) {
                case "USER_CREATED" -> handleUserCreated(event);
                case "USER_UPDATED" -> handleUserUpdated(event);
                case "USER_DELETED" -> handleUserDeleted(event);
                default -> log.warn("[KafkaConsumer] 未知事件类型 eventType={}", event.eventType());
            }

            // 手动确认
            acknowledgment.acknowledge();
            log.info("[KafkaConsumer] 消息处理完成 offset={}", record.offset());
        } catch (Exception e) {
            log.error("[KafkaConsumer] 消息处理异常 offset={}", record.offset(), e);
            // 根据业务需要决定是否重试或直接确认跳过
            acknowledgment.acknowledge();
        }
    }

    private void handleUserCreated(UserEventMessage event) {
        log.info("[KafkaConsumer] 处理用户创建事件 userId={}", event.data());
    }

    private void handleUserUpdated(UserEventMessage event) {
        log.info("[KafkaConsumer] 处理用户更新事件 userId={}", event.data());
    }

    private void handleUserDeleted(UserEventMessage event) {
        log.info("[KafkaConsumer] 处理用户删除事件 userId={}", event.data());
    }

    /**
     * 事件消息体
     */
    public record UserEventMessage(String eventType, Object data) {
    }
}