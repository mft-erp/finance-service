package mft.finance.dto.response;

import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.AccountType;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Builder

public class AccountResponse {

    private UUID id;
    private String code;
    private String name;
    private AccountType accountType;
    private Boolean active;
    private UUID parentId;
    private String parentName;

}
