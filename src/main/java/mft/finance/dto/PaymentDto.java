package mft.finance.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class PaymentDto {
    private String paymentNumber;
    private Long typeId;
    private Long methodId;
    private  Long statusId;
    private LocalDate paymentDate;
    private String counterPartyPayment;
    private Long personId;
    private Long treasuryAccountId;
    private Long journalEntryId;
}
