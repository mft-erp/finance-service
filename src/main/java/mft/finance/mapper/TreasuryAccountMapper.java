package mft.finance.mapper;

import mft.finance.dto.request.TreasuryAccountRequest;
import mft.finance.dto.response.TreasuryAccountResponse;
import mft.finance.model.TreasuryAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface TreasuryAccountMapper extends BaseMapper<TreasuryAccount, TreasuryAccountRequest, TreasuryAccountResponse>{

    @Override
    @Mapping(target = "ledgerAccountId",source = "ledgerAccount.id" )
    @Mapping(target = "ledgerAccountName",source = "ledgerAccount.name" )
    TreasuryAccountResponse toDto(TreasuryAccount entity);
}
