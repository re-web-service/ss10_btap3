package com.bai03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Bai03Application {

    static void main(String[] args) {
        SpringApplication.run(Bai03Application.class, args);
    }

}
