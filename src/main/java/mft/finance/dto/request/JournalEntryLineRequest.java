package mft.finance.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.EntrySide;

import java.math.BigDecimal;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class JournalEntryLineRequest {

    @NotNull @Positive
    @Digits(integer = 18, fraction = 2)
    private BigDecimal amount;

    @NotNull
    private EntrySide side;

    @NotBlank
    @Size(max = 100)
    private String description;

    @NotNull @Positive
    private Long departmentId;

    @NotNull
    private UUID accountId;

    @NotNull
    private UUID journalEntryId;


}
