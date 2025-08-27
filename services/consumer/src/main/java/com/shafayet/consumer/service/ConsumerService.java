package com.shafayet.consumer.service;

import com.shafayet.consumer.dto.Person;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    Logger log = LoggerFactory.getLogger(ConsumerService.class);

    @KafkaListener(groupId = "consumerGroup1",
            topics = "kafka-topic",
            containerFactory = "stringKafkaListenerContainerFactory"
    )
    public void consumeTopic(String message){

        log.info("==> Kafka consumer successfully consume message: ({})", message);

    }


    @KafkaListener(groupId = "consumerGroup1", topics = "kafka-topic-person"
    ,containerFactory = "jsonKafkaListenerContainerFactory"
    )
    public void consumePersonTopic(Person person){

        log.info("==> Kafka consumer successfully consume person: ({})", person);

    }


}
