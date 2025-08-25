package com.shafayet.consumer.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    Logger log = LoggerFactory.getLogger(ConsumerService.class);

    @KafkaListener(groupId = "consumerGroup1", topics = "kafka-topic")
    public void consumeTopic(String message){

        log.info("==> Kafka consumer successfully consume message: ({})", message);

    }


}
