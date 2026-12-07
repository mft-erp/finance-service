package mft.finance.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.model.AccountType;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class AccountDto {

    private String code;
    private String name;
    private AccountType type;
    private Boolean active;
    private Long parentId;
    private Long treasuryAccountId;
}
