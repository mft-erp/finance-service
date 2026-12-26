package mft.finance.dto.request;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.TreasuryAccountType;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class TreasuryAccountDto {

    private TreasuryAccountType type;
    private String accountNumber;
    private Boolean active;
    private Long paymentsId;
}
