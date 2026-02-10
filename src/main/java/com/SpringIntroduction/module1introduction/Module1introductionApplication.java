package com.SpringIntroduction.module1introduction;

import com.SpringIntroduction.module1introduction.practiceAssignDI.Campaign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.SpringIntroduction.module1introduction.practiceAssignment.engine;

@SpringBootApplication
public class Module1introductionApplication implements CommandLineRunner {

//	@Autowired
//	LearningBeans test;

	//Constructor Injection
	private final LearningBeans test;
	private final Campaign testcampaign;

	public Module1introductionApplication(Campaign testcampaign, LearningBeans test){
		this.test = test;
		this.testcampaign = testcampaign;
	}

	public static void main(String[] args) {
		SpringApplication.run(Module1introductionApplication.class, args);
	}

	@Override
	public void run(String... args){
		test.BeansIntroduction();

		//******************** normal class and objects ********************
//		engine car = new engine();
//
//		car.setName("Tata");
//		car.setType(2);
//
//		System.out.println(car.getType());
//		System.out.println(car.getName());

		//Using DI
		testcampaign.getDetails();

	}
}
