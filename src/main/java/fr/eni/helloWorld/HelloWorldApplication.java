package fr.eni.helloWorld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class HelloWorldApplication {

	public static void main(String[] args) {

        ApplicationContext appContext = SpringApplication.run(HelloWorldApplication.class, args);
/*
        HelloWorldService helloWorldService = appContext.getBean(HelloWorldService.class);
        HelloWorldService helloWorldService2 = appContext.getBean("helloWorldServiceImpl",
                HelloWorldService.class);

        System.out.println(helloWorldService.sayHello());
        */


	}

}
