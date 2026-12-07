package mft.finance.mapper;

import mft.finance.dto.FiscalPeriodDto;
import mft.finance.model.FiscalPeriod;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface FiscalPeriodMapper extends BaseMapper<FiscalPeriod, FiscalPeriodDto>{
    FiscalPeriod toEntity(FiscalPeriodDto fiscalPeriodDto);
}
