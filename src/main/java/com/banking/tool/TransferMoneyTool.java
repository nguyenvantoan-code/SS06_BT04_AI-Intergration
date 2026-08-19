package com.banking.tool;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.function.Function;

/**
 * Spring AI Function Tool – thực hiện giao dịch chuyển tiền liên ngân hàng.
 *
 * <p>LLM sẽ gọi tool này khi đã thu thập đầy đủ 4 tham số bắt buộc:
 * senderAccountId, receiverAccountNumber, bankCode, amount.
 *
 * <p>Hiện tại là mock: luôn trả về thành công với transactionId ngẫu nhiên.
 */
@Slf4j
@Component
@Description("Thực hiện giao dịch chuyển tiền liên ngân hàng. " +
        "Chỉ gọi tool này khi đã có đầy đủ: senderAccountId, receiverAccountNumber, bankCode và amount.")
public class TransferMoneyTool implements Function<TransferRequest, TransferResult> {

    @Override
    public TransferResult apply(TransferRequest request) {
        log.info("[TransferMoneyTool] Đang xử lý giao dịch: " +
                        "sender={}, receiver={}, bank={}, amount={}",
                request.senderAccountId(),
                request.receiverAccountNumber(),
                request.bankCode(),
                request.amount());

        // ---- Validation tầng Tool (phòng thủ) ----
        if (isBlank(request.senderAccountId())
                || isBlank(request.receiverAccountNumber())
                || isBlank(request.bankCode())
                || request.amount() <= 0) {
            log.error("[TransferMoneyTool] Thiếu tham số bắt buộc, từ chối giao dịch.");
            return new TransferResult(
                    false,
                    null,
                    "Giao dịch thất bại: thiếu thông tin bắt buộc."
            );
        }

        // ---- Mock thành công ----
        String txId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        log.info("[TransferMoneyTool] Giao dịch thành công. transactionId={}", txId);

        return new TransferResult(
                true,
                txId,
                String.format("Chuyển %,d VNĐ từ tài khoản %s đến tài khoản %s tại %s thành công.",
                        request.amount(),
                        request.senderAccountId(),
                        request.receiverAccountNumber(),
                        request.bankCode())
        );
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
