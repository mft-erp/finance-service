package mft.finance.dto.response;

import lombok.*;
import mft.finance.enums.TreasuryAccountType;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@SuperBuilder
public class TreasuryAccountResponse {

    private UUID id;

    private TreasuryAccountType type;

    private String accountNumber;

    private Boolean active;

    private UUID ledgerAccountId;

    private String ledgerAccountName;
}
