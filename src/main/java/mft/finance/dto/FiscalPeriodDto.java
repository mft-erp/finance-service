package mft.finance.dto;
import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.model.JournalEntry;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class FiscalPeriodDto {

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean close;

    private Long journalEntry;
}
