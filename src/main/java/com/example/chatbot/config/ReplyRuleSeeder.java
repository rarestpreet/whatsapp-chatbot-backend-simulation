package com.example.chatbot.config;

import com.example.chatbot.entity.ReplyRule;
import com.example.chatbot.repository.ReplyRuleRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@NullMarked
public class ReplyRuleSeeder implements CommandLineRunner {

    private final ReplyRuleRepository replyRuleRepository;

    @Override
    public void run(String... args) {
        if (replyRuleRepository.count() > 0) {
            return;
        }

        List<ReplyRule> defaults = List.of(
                ReplyRule.builder().keyword("hi").reply("Hello").build(),
                ReplyRule.builder().keyword("hello").reply("Hello").build(),
                ReplyRule.builder().keyword("hey").reply("Hello").build(),
                ReplyRule.builder().keyword("bye").reply("Goodbye").build(),
                ReplyRule.builder().keyword("default").reply("Sorry, I don't understand").build(),
                ReplyRule.builder().keyword("invalid").reply("Invalid message").build()
        );

        replyRuleRepository.saveAll(defaults);
    }
}
