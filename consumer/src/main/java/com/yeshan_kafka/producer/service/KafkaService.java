package com.yeshan_kafka.producer.service;


import com.yeshan_kafka.producer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private Course course;  // store the object, not a string

    @KafkaListener(topics = "yeshan", groupId = "yeshan-group")
    public void consume(Course course) {
        this.course = course;
        System.out.println("Received: " + course); // helpful for debugging
    }

    public String getMessage() {
        return course != null ? course.toString() : "No message received yet";
    }
}
