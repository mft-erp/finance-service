package mft.finance.mapper;

import mft.finance.dto.FiscalPeriodDto;
import mft.finance.model.FiscalPeriod;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Repository;

@Mapper(config = MapStructConfig.class)
public interface FiscalPeriodMapper extends BaseMapper<FiscalPeriod, FiscalPeriodDto>{
}
