package mft.finance.dto.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class FiscalPeriodDtoRequest {

    @NotBlank
    @Size(max = 100)
    private String fiscalName;
    @NotNull
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;


    @AssertTrue
    public boolean isDateRangeValid() {
        if (startDate == null || endDate == null) return true;
        return endDate.isAfter(startDate);
    }
}
