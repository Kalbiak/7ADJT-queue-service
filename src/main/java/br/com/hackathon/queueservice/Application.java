package br.com.hackathon.queueservice;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;

@EnableRabbit
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}