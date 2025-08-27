package com.shafayet.producer.service;

import com.shafayet.producer.dto.Person;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {

    Logger log = LoggerFactory.getLogger(ProducerService.class);

    KafkaTemplate<String, String> stringKafkaTemplate;
    KafkaTemplate<String, Object> jsonKafkaTemplate;

    public ProducerService(KafkaTemplate<String, String> stringKafkaTemplate, KafkaTemplate<String, Object> jsonKafkaTemplate) {
        this.stringKafkaTemplate = stringKafkaTemplate;
        this.jsonKafkaTemplate = jsonKafkaTemplate;
    }

    public void sendMessage(String message){
        stringKafkaTemplate.send("kafka-topic", message);
        log.info("==> Producer send this message to this topic: ({})", message);
    }

    public void sendPerson(Person person){
        jsonKafkaTemplate.send("kafka-topic-person", person);
        log.info("==> Producer send this person to this topic: ({})", person);
    }



}
