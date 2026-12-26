package mft.finance.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.TreasuryAccountType;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class TreasuryAccountDtoRequest {

    @NotNull
    private TreasuryAccountType type;
    @NotBlank
    @Size(max = 20)
    private String accountNumber;
    @NotNull
    private Boolean active;

    @NotNull
    private UUID ledgerAccountId;

}
