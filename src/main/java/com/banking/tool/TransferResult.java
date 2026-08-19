package com.banking.tool;

/**
 * Kết quả trả về sau khi thực hiện giao dịch chuyển tiền.
 */
public record TransferResult(

        boolean success,

        String transactionId,

        String message
) {
}
