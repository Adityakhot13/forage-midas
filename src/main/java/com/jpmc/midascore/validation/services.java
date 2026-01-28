package com.jpmc.midascore.service;
import org.springframework.beans.factory.annotation.Value;
import com.jpmc.midascore.foundation.Transaction;
import org.springframework.kafka.annotation.KafkaListener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class services{
    private String message;

    public String getMessage() {
        return message;
    }

    @KafkaListener(topics = "${general.kafka-topic}", groupId = "grp")
    public void consume(Transaction t){
        System.out.println(t);

    }
}