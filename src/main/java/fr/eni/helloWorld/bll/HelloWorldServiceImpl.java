package fr.eni.helloWorld.bll;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service("helloWorldService")
@Profile({"anglais", "default"})
//@Component
public class HelloWorldServiceImpl implements HelloWorldService {

    public String sayHello(){
        return "Hello World !!!!";
    }
}
