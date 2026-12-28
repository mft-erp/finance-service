package mft.finance.dto.response;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.EntrySide;
import mft.finance.enums.JournalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Builder

public class JournalEntryLineResponse {

    private UUID id;
    private BigDecimal amount;
    private EntrySide side;
    private String description;
    private Long departmentId;
    private UUID accountId;
    private String accountName;
    private UUID journalEntryId;

}
