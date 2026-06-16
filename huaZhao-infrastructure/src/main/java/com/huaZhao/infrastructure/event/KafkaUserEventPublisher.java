package com.huaZhao.infrastructure.event;

import com.alibaba.fastjson2.JSON;
import com.huaZhao.client.dto.UserDTO;
import com.huaZhao.domain.user.event.UserEventPublisher;
import com.huaZhao.infrastructure.config.KafkaConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import org.springframework.util.concurrent.ListenableFutureCallback;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaUserEventPublisher implements UserEventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Override
    public void publishUserCreated(UserDTO user) {
        sendMessage("USER_CREATED", user);
    }

    @Override
    public void publishUserUpdated(UserDTO user) {
        sendMessage("USER_UPDATED", user);
    }

    @Override
    public void publishUserDeleted(Long userId) {
        String message = JSON.toJSONString(new UserEventMessage("USER_DELETED", userId));
        send(message);
    }

    private void sendMessage(String eventType, UserDTO user) {
        String message = JSON.toJSONString(new UserEventMessage(eventType, user));
        send(message);
    }

    private void send(String message) {
        kafkaTemplate.send(KafkaConfig.TOPIC_USER_CHANGE, message)
                .addCallback(new ListenableFutureCallback<SendResult<String, String>>() {
                    @Override
                    public void onSuccess(SendResult<String, String> result) {
                        log.info("[Kafka] 消息发送成功 topic={} offset={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().offset());
                    }

                    @Override
                    public void onFailure(Throwable ex) {
                        log.error("[Kafka] 消息发送失败 message={}", message, ex);
                    }
                });
    }

    private record UserEventMessage(String eventType, Object data) {}
}