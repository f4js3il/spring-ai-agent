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
    ApplicationRunner reviewOneTalk(Talks talks, Agent<Talk, Panel> committee) {
        return args -> {
            int index = args.containsOption("talk") ? Integer.parseInt(args.getOptionValues("talk").getFirst()) : 0;
            Talk talk = talks.get(index);

            long start = System.currentTimeMillis();
            Panel panel = committee.result(talk).output();
            long seconds = (System.currentTimeMillis() - start) / 1000;

            System.out.println("Talk: " + talk.title() + " [" + talk.track() + "]");
            System.out.println();
            print("Track fit", panel.trackFit());
            print("Audience", panel.audience());
            print("Title", panel.title());
            System.out.println("Average: %.1f/5 (the panel took %ds)".formatted(panel.averageScore(), seconds));
        };
    }

    private static void print(String reviewer, Review review) {
        System.out.println(reviewer + ": " + review.score() + "/5");
        System.out.println("  + " + review.strength());
        System.out.println("  - " + review.concern());
        System.out.println();
    }
}
