package com.api.springaiagent;

import org.springframework.ai.agent.Agent;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;



@SpringBootApplication
public class SpringAiAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAiAgentApplication.class, args);
    }

    @Bean
    ApplicationRunner reviewTalks(Talks talks, Agent<String, Review> trackFitReviewer) {
        return args -> {
            for (Talk talk : talks.all().subList(0, 5)) {
                Review review = trackFitReviewer.result(talk.toPrompt()).output();

                System.out.println(review.score() + "/5  " + talk.title() + " [" + talk.track() + "]");
                System.out.println("  + " + review.strength());
                System.out.println("  - " + review.concern());
                System.out.println();
            }
        };
    }

}
