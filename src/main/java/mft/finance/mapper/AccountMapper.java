package mft.finance.mapper;

import mft.finance.dto.request.AccountDtoRequest;
import mft.finance.model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface AccountMapper extends BaseMapper<Account, AccountDtoRequest> {
}
