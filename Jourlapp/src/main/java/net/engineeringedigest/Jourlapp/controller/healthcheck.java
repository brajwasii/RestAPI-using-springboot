package net.engineeringedigest.Jourlapp.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class healthcheck {

    @GetMapping("/healthcheck")
    public String healthcheck(){
        return "tu hi nirankar me teri sarna menu baks lo this is my best heartbeat";
    }


}
