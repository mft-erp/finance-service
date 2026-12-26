package mft.finance.dto.request;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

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
