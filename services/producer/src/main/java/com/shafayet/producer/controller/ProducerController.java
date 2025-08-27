package com.shafayet.producer.controller;

import com.shafayet.producer.dto.Person;
import com.shafayet.producer.service.ProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer")
public class ProducerController {

    Logger log  = LoggerFactory.getLogger(ProducerController.class);

    ProducerService producerService;

    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/kafka-topic/send-message")
    public String sendMessageToTopic(@RequestBody String message){
        log.info("==> Controller send this message to producer: ({})", message);
        producerService.sendMessage(message);
        return "Message send to topic successfully";
    }


    @PostMapping("/kafka-topic-person/send-person")
    public String sendPersonObject(@RequestBody Person person){
        log.info("==> Controller send this person to producer: ({})", person);
        producerService.sendPerson(person);
        return "Person send to topic successfully";
    }

}
