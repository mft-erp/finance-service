package mft.finance.mapper;

import mft.finance.dto.request.PaymentDto;
import mft.finance.model.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PaymentMapper extends BaseMapper<Payment, PaymentDto>{
}
