package com.banking.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.stereotype.Service;

/**
 * Service xử lý hội thoại với Banking AI Agent.
 * Mỗi cuộc hội thoại được phân biệt bởi conversationId,
 * Spring AI sẽ tự động inject đúng lịch sử hội thoại thông qua MessageChatMemoryAdvisor.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BankingAgentService {

    private final ChatClient chatClient;

    /**
     * Gửi tin nhắn của người dùng đến Banking AI Agent và nhận phản hồi.
     *
     * @param conversationId ID phiên hội thoại (dùng để phân biệt các cuộc trò chuyện khác nhau)
     * @param userMessage    Nội dung tin nhắn từ người dùng
     * @return Phản hồi từ AI Agent
     */
    public String chat(String conversationId, String userMessage) {
        log.debug("[BankingAgentService] conversationId={}, message={}", conversationId, userMessage);

        String response = chatClient.prompt()
                .user(userMessage)
                .advisors(advisorSpec ->
                        advisorSpec.param(MessageChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY, conversationId)
                )
                .call()
                .content();

        log.debug("[BankingAgentService] response={}", response);
        return response;
    }
}
