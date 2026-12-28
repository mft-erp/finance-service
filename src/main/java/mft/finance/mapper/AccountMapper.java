package mft.finance.mapper;

import mft.finance.dto.request.AccountRequest;
import mft.finance.dto.response.AccountResponse;
import mft.finance.model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface AccountMapper extends BaseMapper<Account, AccountRequest, AccountResponse> {

    @Override
    @Mapping(target = "parentId", source = "parent.id")
    AccountResponse toDto(Account entity);

}
