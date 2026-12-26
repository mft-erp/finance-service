package mft.finance.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.PaymentMethod;
import mft.finance.enums.PaymentStatus;
import mft.finance.enums.PaymentType;
import mft.finance.enums.TreasuryAccountType;
import mft.finance.model.JournalEntry;
import mft.finance.model.TreasuryAccount;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class PaymentDtoRequest {

    @NotBlank
    @Size(max = 20)
    private String paymentNumber;
    @NotNull
    private PaymentType type;
    @NotNull
    private PaymentMethod method;
    @NotNull
    private TreasuryAccountType treasuryAccountType;
    @NotNull @Positive @Digits(integer = 18, fraction = 2)
    private BigDecimal amount;
    @NotNull
    private LocalDate paymentDate;
    @NotNull
    private UUID personId;
    @NotBlank @Size(max = 20)
    private String counterPartyPayment;
    @Size(max = 100)
    private String description;

    @NotNull
    private UUID treasuryAccountId;
    private UUID journalEntryId;


}
