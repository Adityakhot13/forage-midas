package com.jpmc.midascore.validation;
import com.jpmc.midascore.foundation.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import com.jpmc.midascore.repository.UserRepository;
import com.jpmc.midascore.entity.UserRecord;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class varifier
{

    @Autowired
    UserRepository repo;
    public float isCreditable(Transaction tr){

        UserRecord sender =  repo.findById(tr.getSenderId());
        UserRecord reciever =  repo.findById(tr.getRecipientId());
        if(sender.getBalance()>tr.getAmount()){
//            sender.setBalance(sender.getBalance()-tr.getAmount());
            reciever.setBalance(reciever.getBalance()+tr.getAmount());

//            repo.save(sender);
            repo.save(reciever);
            UserRecord reciever1 =  repo.findById(tr.getRecipientId());
            return reciever1.getBalance();
        }
        else return 0F;
//        float balence = tr.senderId

    }

    public  void getRecords(){
        Iterable<UserRecord> records = repo.findAll();

        for( UserRecord rec  :records ){
            System.out.println("name :" + rec.getName() +" Balaence :" +rec.getBalance());
        }

    }

}