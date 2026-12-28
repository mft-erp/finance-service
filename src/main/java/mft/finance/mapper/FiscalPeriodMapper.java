package mft.finance.mapper;

import mft.finance.dto.request.FiscalPeriodRequest;
import mft.finance.dto.response.FiscalPeriodResponse;
import mft.finance.model.FiscalPeriod;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface FiscalPeriodMapper extends BaseMapper<FiscalPeriod, FiscalPeriodRequest, FiscalPeriodResponse>{
}
