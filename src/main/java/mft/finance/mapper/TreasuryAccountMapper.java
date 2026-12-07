package mft.finance.mapper;

import mft.finance.dto.TreasuryAccountDto;
import mft.finance.model.TreasuryAccount;
import org.mapstruct.Mapper;

@Mapper(config =  MapStructConfig.class)
public interface TreasuryAccountMapper extends BaseMapper<TreasuryAccount, TreasuryAccountDto>{

    TreasuryAccount toEntity(TreasuryAccountDto treasuryAccountDto);
}
