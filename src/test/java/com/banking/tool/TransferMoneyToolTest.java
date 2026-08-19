package com.banking.tool;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit test cho TransferMoneyTool.
 */
class TransferMoneyToolTest {

    private TransferMoneyTool transferMoneyTool;

    @BeforeEach
    void setUp() {
        transferMoneyTool = new TransferMoneyTool();
    }

    @Test
    @DisplayName("Giao dịch thành công khi đủ thông tin hợp lệ")
    void shouldReturnSuccessWhenAllParamsValid() {
        // Arrange
        TransferRequest request = new TransferRequest(
                "ACC001",
                "123456",
                "TCB",
                100_000L
        );

        // Act
        TransferResult result = transferMoneyTool.apply(request);

        // Assert
        assertThat(result.success()).isTrue();
        assertThat(result.transactionId()).isNotBlank();
        assertThat(result.transactionId()).startsWith("TXN-");
        assertThat(result.message()).contains("100,000 VNĐ");
    }

    @Test
    @DisplayName("Giao dịch thất bại khi senderAccountId trống")
    void shouldReturnFailureWhenSenderAccountIdIsBlank() {
        TransferRequest request = new TransferRequest("", "123456", "TCB", 100_000L);

        TransferResult result = transferMoneyTool.apply(request);

        assertThat(result.success()).isFalse();
        assertThat(result.transactionId()).isNull();
    }

    @Test
    @DisplayName("Giao dịch thất bại khi amount <= 0")
    void shouldReturnFailureWhenAmountIsZero() {
        TransferRequest request = new TransferRequest("ACC001", "123456", "TCB", 0L);

        TransferResult result = transferMoneyTool.apply(request);

        assertThat(result.success()).isFalse();
    }

    @Test
    @DisplayName("Giao dịch thất bại khi bankCode null")
    void shouldReturnFailureWhenBankCodeIsNull() {
        TransferRequest request = new TransferRequest("ACC001", "123456", null, 200_000L);

        TransferResult result = transferMoneyTool.apply(request);

        assertThat(result.success()).isFalse();
    }

    @Test
    @DisplayName("transactionId là duy nhất cho mỗi giao dịch")
    void shouldGenerateUniqueTransactionIds() {
        TransferRequest request = new TransferRequest("ACC001", "123456", "VCB", 50_000L);

        TransferResult result1 = transferMoneyTool.apply(request);
        TransferResult result2 = transferMoneyTool.apply(request);

        assertThat(result1.transactionId()).isNotEqualTo(result2.transactionId());
    }
}
