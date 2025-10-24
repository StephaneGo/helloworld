package fr.eni.helloWorld.bll;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service("bonjourMondeService")
@Profile("francais")
//@Primary
public class BonjourMondeServiceImpl implements HelloWorldService {
    @Override
    public String sayHello() {
        return "Bonjour le monde !";
    }
}
