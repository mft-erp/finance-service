package mft.finance.mapper;

import mft.finance.dto.AccountDto;
import mft.finance.model.Account;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface AccountMapper extends BaseMapper<Account, AccountDto>{
    Account toEntity(AccountDto dto);
}
