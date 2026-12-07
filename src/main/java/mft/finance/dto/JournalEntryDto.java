package mft.finance.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.model.JournalStatus;

import java.time.LocalDate;
import java.util.List;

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
