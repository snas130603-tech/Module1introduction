package com.SpringIntroduction.module1introduction.implNotification;

import com.SpringIntroduction.module1introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
//@Component("SMSNotify")
@ConditionalOnProperty(name = "notification.type" , havingValue = "email", matchIfMissing = false)
public class SmsNotification implements NotificationService {

    @Override
    public void sendMsg(String message){
        System.out.println("SMS sending " + message);
    }
}
