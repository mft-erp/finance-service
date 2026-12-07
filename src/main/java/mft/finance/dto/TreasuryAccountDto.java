package mft.finance.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.model.Payment;
import mft.finance.model.TreasuryAccountType;

import java.util.List;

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
