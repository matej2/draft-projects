package org.example;

import org.example.services.GeminiService;
import org.example.services.WikiService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication
public class Main {

    static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public CommandLineRunner initData(GeminiService geminiService, WikiService wikiService) throws Exception {
        return args -> {
            String response = wikiService.getPageContent("Dobrna");
            System.out.println(response);

            String summary = geminiService.getAnswer(response);
            System.out.println(summary);
        };

    }
}