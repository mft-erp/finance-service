package mft.finance.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@SuperBuilder
public class FiscalPeriodResponse {

    private UUID id;

    private String fiscalName;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean close;
}
