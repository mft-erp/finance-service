package mft.finance.dto.request;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.JournalStatus;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class JournalEntryDto {

    private String entryNumber;
    private LocalDate entryDate;
    private String description;
    private Long createdByUserId;
    private JournalStatus status;

    private String sourceService;
    private Long sourceReferenceId;

    private Long fiscalPeriodId;
    private Long paymentId;

    private Long reversalOfId;
    private Long reversedById;

    private Long journalEntryLinesId;
}
