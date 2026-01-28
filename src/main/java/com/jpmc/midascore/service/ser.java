package com.jpmc.midascore.service;
import org.springframework.beans.factory.annotation.Value;
import com.jpmc.midascore.foundation.Transaction;
import org.springframework.kafka.annotation.KafkaListener;

import com.jpmc.midascore.repository.UserRepository;
import com.jpmc.midascore.entity.UserRecord;

import com.jpmc.midascore.validation.varifier;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class ser{

    @Autowired
    varifier ver;

    public Transaction getT() {
        return t;
    }

    public void setT(Transaction t) {
        this.t = t;
    }

    Transaction t;



    @KafkaListener(topics = "${general.kafka-topic}", groupId = "grp")
    public void consume(Transaction tx){
        System.out.println(tx);

        t=tx;


    }

    public Transaction getAmmount(){
        float f = ver.isCreditable(t);

        return new Transaction(f);

    }

//    public void records(){
//       List<UserRecord> records1= ver.getRecords();
//        for( UserRecord rec  :records1 ){
//            System.out.println("name :" + rec.getName() +" Balaence :" +rec.getBalance());
//        }
//    }
}