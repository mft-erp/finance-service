package mft.finance.dto.response;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.JournalStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Builder

public class JournalEntryResponse {

    private UUID id;
    private String entryNumber;
    private LocalDate entryDate;
    private String description;
    private JournalStatus status;
    private Long createdByUserId;
    private String sourceService;
    private Long sourceReferenceId;
    private UUID fiscalPeriodId;
    private String fiscalName;
    private UUID reversalOfId;
    private UUID paymentId;
    private List<JournalEntryLineResponse> journalEntryLines;

}
