package mft.finance.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.AccountType;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class AccountDtoRequest {
    @NotBlank
    @Size(max = 50)
    private String code;

    @NotBlank @Size(max = 100)
    private String name;

    @NotNull
    private AccountType accountType;
    @NotNull
    private Boolean active;

    private UUID parentId;
}
