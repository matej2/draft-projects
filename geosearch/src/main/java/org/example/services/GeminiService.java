package org.example.services;

import com.google.genai.errors.ApiException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {
    private final ChatClient chatClient;
    private final GoogleGenAiChatOptions.Builder options;

    @Value("${spring.ai.enabled}")
    private boolean isAiEnabled;

    private String instructions = """
    You are a tourist guide. Your clients are hikers and tourists. You want to prepare a game for them. You need to prepare a photo hunt game. You will receive a description of a location. You will choose a certain objects from this location. You will prepare a challenge for your client to find and photograph these objects. These challenges need to be difficult enough and doable. Each challenge should include a title, hint, second easier hint, general location, difficulty and keyword cv verification-.
    
    Format these challenges so that its results can be processes using an app that uses computer vision.Response should be formatted as a list.
    """;

    public String getAnswer(String content) {
        String chatResponse = "";

        if (!isAiEnabled) {
            return null;
        }

        try {
            chatResponse = chatClient
                    .prompt(instructions)
                    .user(content)
                    .options(this.options)
                    .call()
                    .entity(new ParameterizedTypeReference<>() {
                    });
        } catch (RuntimeException ex) {
            if (ex.getCause() instanceof ApiException apiEx && apiEx.code() == 429) {
                log.error("Api rate limit error");
            }
        }

        return chatResponse;

    }
}
