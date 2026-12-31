package com.learning.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class MultiModelChatService {

    private ChatClient openAiChatClient;
    private ChatClient ollamaChatClient;

    public MultiModelChatService(ChatClient openAiChatClient, ChatClient ollamaChatClient){
        this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    public String chatWithOpenAi(String userInput) {
        return openAiChatClient.prompt(userInput).call().content();
    }

    public String chatWithOllama(String userInput){
        return ollamaChatClient.prompt(userInput).call().content();
    }
}
