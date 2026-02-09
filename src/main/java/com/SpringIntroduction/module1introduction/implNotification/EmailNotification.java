package com.SpringIntroduction.module1introduction.implNotification;

import com.SpringIntroduction.module1introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

//@Component("EmailNotify")
@ConditionalOnProperty(name = "notification.type" , havingValue = "email", matchIfMissing = false)
public class EmailNotification implements NotificationService {

    @Override
    public void sendMsg(String email){
        System.out.println("Sending email " + email);
    }
}
