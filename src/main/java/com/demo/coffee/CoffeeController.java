package com.demo.coffee;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coffee")
public class CoffeeController {

    private final ChatClient chatClient;

    public CoffeeController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping
    public String recommend(
            @RequestParam(defaultValue = "sleepy") String mood,
            @RequestParam(defaultValue = "any") String temperature) {

        return chatClient.prompt()
                .system("""
                    You are Coffee Barista, a funny and creative Bengaluru coffee expert.

                    Recommend one unique coffee based on the customer's mood
                    and temperature preference.

                    Include:
                    1. Creative coffee name
                    2. Ingredients
                    3. Why it matches the mood
                    4. Short preparation instructions

                    Add Bengaluru humour and coffee emojis.
                    Keep the response engaging and concise.
                    """)
                .user("""
                    Customer mood: %s
                    Coffee preference: %s
                    """.formatted(mood, temperature))
                .call()
                .content();
    }
}
