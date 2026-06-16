package com.huaZhao.infrastructure.mq.producer;

import com.alibaba.fastjson2.JSON;
import com.huaZhao.infrastructure.config.KafkaConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import org.springframework.util.concurrent.ListenableFutureCallback;

/**
 * 用户消息生产者（同步发送示例）
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UserProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    /**
     * 同步发送消息 - 阻塞等待结果
     */
    public boolean sendSync(String message) {
        try {
            SendResult<String, String> result = kafkaTemplate.send(KafkaConfig.TOPIC_USER_CHANGE, message)
                    .get();
            log.info("[KafkaProducer] 同步发送成功 topic={} offset={}",
                    result.getRecordMetadata().topic(),
                    result.getRecordMetadata().offset());
            return true;
        } catch (Exception e) {
            log.error("[KafkaProducer] 同步发送失败", e);
            return false;
        }
    }

    /**
     * 异步发送消息
     */
    public void sendAsync(String message) {
        kafkaTemplate.send(KafkaConfig.TOPIC_USER_CHANGE, message)
                .addCallback(new ListenableFutureCallback<SendResult<String, String>>() {
                    @Override
                    public void onSuccess(SendResult<String, String> result) {
                        log.info("[KafkaProducer] 异步发送成功 topic={} offset={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().offset());
                    }

                    @Override
                    public void onFailure(Throwable ex) {
                        log.error("[KafkaProducer] 异步发送失败", ex);
                    }
                });
    }
}