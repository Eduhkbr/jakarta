package org.eduhkbr.servidoresapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class ServidoresAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServidoresAppApplication.class, args);
    }

}
