package mft.finance.dto.request;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.AccountType;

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
