package mft.finance.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.JournalStatus;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class JournalEntryDtoRequest {

    @NotBlank
    @Size(max = 20)
    private String entryNumber;
    @NotNull
    private LocalDate entryDate;
    @NotBlank @Size(max = 50)
    private String description;
    private Long createdByUserId;
    @NotBlank
    private String sourceService;
    @NotNull
    private Long sourceReferenceId;
    @NotNull
    private UUID fiscalPeriodId;
    private UUID reversalOfId;

}
