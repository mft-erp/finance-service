package mft.finance.dto.request;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.EntrySide;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class JournalEntryLineDto {

    private BigDecimal amount;
    private EntrySide side;
    private String description;
    private Long departmentId;
    private Long accountId;
    private Long journalEntryId;


}
