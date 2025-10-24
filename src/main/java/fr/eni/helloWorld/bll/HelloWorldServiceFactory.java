package fr.eni.helloWorld.bll;

public class HelloWorldServiceFactory {

    private static HelloWorldService instance;

    private HelloWorldServiceFactory(){

    }

    public static HelloWorldService getInstance(){
        if(instance==null){
            instance = new HelloWorldServiceImpl();
        }
        return instance;
    }
}
