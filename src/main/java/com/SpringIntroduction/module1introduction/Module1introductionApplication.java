package com.SpringIntroduction.module1introduction;

//import com.SpringIntroduction.module1introduction.implNotification.EmailNotification;
//import com.SpringIntroduction.module1introduction.implNotification.SmsNotification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.alice.bakery.Frosting;

@SpringBootApplication(scanBasePackages = {
		"com.SpringIntroduction.module1introduction",
		"com.alice.bakery"
})
public class Module1introductionApplication implements CommandLineRunner {

	//************ using Autowired DI not preferred on production ********//
//	@Autowired
//	NotificationService notificationObj;


	//*********** Constructor Dependency Injection ******************//
//	final NotificationService notificationObj;
	final Frosting frosting;


	public Module1introductionApplication(Frosting frosting){

//		this.notificationObj = notificationObj;
		this.frosting = frosting;
	}

	public static void main(String[] args) {
		SpringApplication.run(Module1introductionApplication.class, args);
	}

	@Override
	public void run(String... args){

		//normal java object creation
//		NotificationService notification = new SmsNotification();
//		NotificationService emailNotification = new EmailNotification();
//		emailNotification.sendMsg("Hello SpringBoot");

		//Using Beans
//		notificationObj.sendMsg("Hello Springboot");
		System.out.println(frosting.getFrostingType());
	}
}
