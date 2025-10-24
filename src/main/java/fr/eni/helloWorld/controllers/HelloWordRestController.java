package fr.eni.helloWorld.controllers;

import fr.eni.helloWorld.bll.HelloWorldService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWordRestController {
    //Couplage fort
    //private HelloWorldServiceImpl  helloWorldServiceImpl;
    //@Autowired => mauvaise pratique aujourd'hui
    private HelloWorldService helloWorldService;//Couplage faible

    /*

    Version sans spring
    public HelloWordRestController(){
        //Couplage fort
        //helloWorldServiceImpl = new HelloWorldServiceImpl();
        helloWorldService = HelloWorldServiceFactory.getInstance();
    }
    */
    //@Autowired
    //injection par constructeur
    public HelloWordRestController(HelloWorldService helloWorldService) {
    //injection par nom
    //public HelloWordRestController(@Qualifier("helloWorldService") HelloWorldService helloWorldService) {
        //Couplage fort
        //helloWorldServiceImpl = new HelloWorldServiceImpl();
        this.helloWorldService = helloWorldService;//shadowing
    }

    //injection par setter pour les beans optionnels
    /*
    public void setHelloWorldService(HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }*/

    //Méthode mappée : route / endpoint /
    @GetMapping("/sayHello")
    public String sayHello(){
        //return "Hello World !!!!";
        return helloWorldService.sayHello();
    }



}
