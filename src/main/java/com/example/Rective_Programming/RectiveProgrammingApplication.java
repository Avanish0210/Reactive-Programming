package com.example.Rective_Programming;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class RectiveProgrammingApplication implements CommandLineRunner {

    private final LearnReactor learnReactor;

    @Override
    public void run(String... args) throws Exception {
        learnReactor.learnReactor();
    }

    public static void main(String[] args) {
		SpringApplication.run(RectiveProgrammingApplication.class, args);
	}

}
