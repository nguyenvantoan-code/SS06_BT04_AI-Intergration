package com.banking.controller;

import com.banking.service.BankingAgentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller cho Banking AI Agent.
 *
 * <p>Endpoint: POST /api/banking/chat
 */
@Slf4j
@RestController
@RequestMapping("/api/banking")
@RequiredArgsConstructor
public class BankingAgentController {

    private final BankingAgentService bankingAgentService;

    /**
     * Chat với Banking AI Agent.
     *
     * <p>Request body:
     * <pre>
     * {
     *   "conversationId": "session-001",
     *   "message": "Chuyển giúp tôi 100k"
     * }
     * </pre>
     *
     * <p>Response:
     * <pre>
     * {
     *   "conversationId": "session-001",
     *   "response": "Tôi đã ghi nhận số tiền 100.000 VNĐ..."
     * }
     * </pre>
     */
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        log.info("[BankingAgentController] POST /api/banking/chat | conversationId={}",
                request.conversationId());

        String agentResponse = bankingAgentService.chat(
                request.conversationId(),
                request.message()
        );

        return ResponseEntity.ok(new ChatResponse(request.conversationId(), agentResponse));
    }

    // ---- Request / Response DTOs ----

    record ChatRequest(
            @NotBlank(message = "conversationId không được để trống")
            String conversationId,

            @NotBlank(message = "message không được để trống")
            String message
    ) {}

    record ChatResponse(
            String conversationId,
            String response
    ) {}
}
