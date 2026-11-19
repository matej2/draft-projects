package org.example.services;

import com.google.genai.errors.ApiException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {
    private final ChatClient chatClient;
    private final GoogleGenAiChatOptions.Builder options;

    public String getAnswer(String content) {
        String chatResponse = "";

        try {
            chatResponse = chatClient
                    .prompt("Write a summary of this article")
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
