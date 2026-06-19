package com.yeshan_kafka.producer.service;


import com.yeshan_kafka.producer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String, Course> kafkaTemplate;


    public  String sendMessage(Course course){
        kafkaTemplate.send("yeshan","course",course);

        return "course message send to kafka server";
    }

}
