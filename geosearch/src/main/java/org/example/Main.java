package org.example;

import org.example.services.GeminiService;
import org.example.services.GeosearchService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication
public class Main {

    static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public CommandLineRunner initData(GeminiService geminiService, GeosearchService geosearchService) throws Exception {
        return args -> {
            String response = geosearchService.searchLocations("test");
            System.out.println(response);

            String summary = geminiService.getAnswer(response);

            System.out.println(summary);
        };

    }
}