package mft.finance.mapper;

import mft.finance.dto.request.TreasuryAccountDtoRequest;
import mft.finance.model.TreasuryAccount;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface TreasuryAccountMapper extends BaseMapper<TreasuryAccount, TreasuryAccountDtoRequest>{
}
