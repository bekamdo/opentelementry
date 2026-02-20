package com.bekamdo.otel;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;




@RestController
public class HomeController {

    private static final Logger log = LoggerFactory.getLogger(HomeController.class);



    @GetMapping("/")
    public String Home(){

            log.info("Home end point was called");
            return "Hello Boys";

    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name){
        log.info("Greeting user: {}",name);
        stimulateWork();
        return "Hello " + name;
    }


    @GetMapping("/slow")
    public String slow() throws InterruptedException {
        log.info("Starting slow process");
        Thread.sleep(500);
        log.info("slow process was completed");

        return "Done";
    }

    private void stimulateWork() {
        try{
            Thread.sleep(500);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
