package dev.ncotic.lrpcs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LrpcsApplication {

    static void main(String[] args) {
        IO.println(System.currentTimeMillis());
        SpringApplication.run(LrpcsApplication.class, args);
    }

}
