package mft.finance.dto.response;

import lombok.*;
import mft.finance.enums.PaymentMethod;
import mft.finance.enums.PaymentStatus;
import mft.finance.enums.PaymentType;
import mft.finance.enums.TreasuryAccountType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@SuperBuilder
public class PaymentResponse {

    private UUID id;

    private String paymentNumber;

    private PaymentStatus paymentStatus;

    private PaymentType paymentType;

    private PaymentMethod paymentMethod;

    private TreasuryAccountType treasuryAccountType;

    private BigDecimal amount;

    private LocalDate paymentDate;

    private UUID personId;

    private String counterPartyPayment;

    private String description;

    private UUID treasuryAccountId;

    private String treasuryAccountNumber;

    private UUID journalEntryId;
}
