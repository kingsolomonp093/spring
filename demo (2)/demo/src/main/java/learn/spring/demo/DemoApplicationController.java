package learn.spring.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoApplicationController {
    @GetMapping("/hello")
    String sayHelloda(){
        return "Hi Bros!";
    }
}
