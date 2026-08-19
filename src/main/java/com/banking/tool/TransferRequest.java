package com.banking.tool;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

/**
 * Tham số bắt buộc để thực hiện giao dịch chuyển tiền.
 * Spring AI sẽ generate JSON Schema từ record này để LLM biết cách gọi tool.
 */
public record TransferRequest(

        @JsonProperty("senderAccountId")
        @JsonPropertyDescription("ID tài khoản của người gửi tiền")
        String senderAccountId,

        @JsonProperty("receiverAccountNumber")
        @JsonPropertyDescription("Số tài khoản người nhận tiền")
        String receiverAccountNumber,

        @JsonProperty("bankCode")
        @JsonPropertyDescription("Mã hoặc tên ngân hàng của người nhận (ví dụ: TCB, VCB, Techcombank)")
        String bankCode,

        @JsonProperty("amount")
        @JsonPropertyDescription("Số tiền cần chuyển (đơn vị VNĐ, ví dụ: 100000)")
        long amount
) {
}
