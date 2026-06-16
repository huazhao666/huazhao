package com.huaZhao.infrastructure.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.listener.ContainerProperties;

/**
 * Kafka 配置
 */
@Configuration
public class KafkaConfig {

    @Value("${kafka.topic.user-change:user-change-topic}")
    private String userChangeTopic;

    public static final String TOPIC_USER_CHANGE = "user-change-topic";

    /**
     * 创建 Topic
     */
    @Bean
    public NewTopic userChangeTopic() {
        return new NewTopic(TOPIC_USER_CHANGE, 3, (short) 1);
    }

    /**
     * Kafka 消费者工厂配置
     */
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerContainerFactory(
            ConsumerFactory<String, String> consumerFactory) {
        ConcurrentKafkaListenerContainerFactory<String, String> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        // 手动提交偏移量
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL);
        // 并发数
        factory.setConcurrency(3);
        return factory;
    }
}