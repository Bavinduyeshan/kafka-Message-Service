package com.yeshan_kafka.producer.controller;


import com.yeshan_kafka.producer.model.Course;
import com.yeshan_kafka.producer.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService service;

    @GetMapping("/get-course")
    public ResponseEntity<String> getCourse() {
        return ResponseEntity.ok(service.getMessage());
    }
}