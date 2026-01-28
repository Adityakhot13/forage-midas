package com.jpmc.midascore.midasController;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.service.ser;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class controller{

    @Autowired
    ser service;

    @PostMapping("/incentive")
    public Transaction setData(){
        Transaction tx  = service.getAmmount();
        System.out.println("Object received");
        System.out.println("!!!!!!!!!!!!!!!!!!!Ammount is : "+tx.getAmount());
        System.out.println(tx);
//        service.listener(st);
        return  tx;
    }

}