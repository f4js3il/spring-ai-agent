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
    ApplicationRunner reviewOneTalk(Talks talks, Agent<Talk, Decision> committee) {
        return args -> {
            int index = args.containsOption("talk") ? Integer.parseInt(args.getOptionValues("talk").getFirst()) : 0;
            Talk talk = talks.get(index);

            Decision decision = committee.result(talk).output();

            System.out.println("Talk: " + talk.title() + " [" + talk.track() + "]");
            System.out.println();
            print("Track fit", decision.panel().trackFit());
            print("Audience", decision.panel().audience());
            print("Title", decision.panel().title());
            System.out.println("Average: %.1f/5".formatted(decision.panel().averageScore()));
            System.out.println("Chair:   " + decision.verdict());
        };
    }

    private static void print(String reviewer, Review review) {
        System.out.println(reviewer + ": " + review.score() + "/5");
        System.out.println("  + " + review.strength());
        System.out.println("  - " + review.concern());
        System.out.println();
    }
}
