package com.learning.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ChatAIConfiguration {

  @Bean
  public ChatClient openAiChatClient(OpenAiChatModel openAiChatModel){
      return ChatClient.builder(openAiChatModel).build();
  }

  @Bean
  public ChatClient ollamaChatClient(OllamaChatModel ollamaChatMode){
      return ChatClient.builder(ollamaChatMode).build();
  }

  @Bean
  public ChatClient googleChatClient(GoogleGenAiChatModel googleGenAiChatModel){
      return ChatClient.builder(googleGenAiChatModel).build();
  }


}
