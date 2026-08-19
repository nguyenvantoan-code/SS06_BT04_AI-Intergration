package com.banking.config;

import com.banking.tool.TransferMoneyTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Cấu hình Spring AI: ChatClient với system prompt Banking Agent,
 * InMemoryChatMemory để duy trì ngữ cảnh hội thoại, và TransferMoneyTool.
 */
@Configuration
public class AiConfig {

    /**
     * ChatMemory dùng InMemory – lưu lịch sử hội thoại theo conversationId.
     */
    @Bean
    public InMemoryChatMemory chatMemory() {
        return new InMemoryChatMemory();
    }

    /**
     * ChatClient được cấu hình sẵn với:
     * - System prompt Banking AI Agent
     * - MessageChatMemoryAdvisor để tự động inject lịch sử hội thoại
     * - TransferMoneyTool làm Function Tool
     */
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder,
                                 InMemoryChatMemory chatMemory,
                                 TransferMoneyTool transferMoneyTool) {
        return builder
                .defaultSystem(BankingSystemPrompt.PROMPT)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                )
                .defaultFunctions(transferMoneyTool)
                .build();
    }
}
