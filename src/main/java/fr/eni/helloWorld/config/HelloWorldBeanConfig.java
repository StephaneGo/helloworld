package fr.eni.helloWorld.config;


import fr.eni.helloWorld.bll.HelloWorldService;
import fr.eni.helloWorld.bll.HelloWorldServiceImpl;
import org.springframework.context.annotation.Bean;

//@Configuration
public class HelloWorldBeanConfig {

    //Définition d'un bean par programmation
    @Bean
    public HelloWorldService helloWorldServiceImpl() {
        return new HelloWorldServiceImpl();
    }
}
