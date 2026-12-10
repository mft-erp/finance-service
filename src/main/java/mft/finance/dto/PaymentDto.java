package mft.finance.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.PaymentMethod;
import mft.finance.enums.PaymentStatus;
import mft.finance.enums.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class PaymentDto {
    private String paymentNumber;

    private PaymentStatus status;

    private PaymentType type;

    private PaymentMethod method;

    @NotNull
    @Positive(message = "Amount Most Be Bigger Than Zero")
    private BigDecimal amount;

    @NotNull
    private LocalDate paymentDate;

    private UUID personId;

    private String counterPartyPayment;


    private String description;

    private Long treasuryAccountId;
    private UUID journalEntryId;

    public void setTreasuryAccountId(UUID id) {

    }
}
