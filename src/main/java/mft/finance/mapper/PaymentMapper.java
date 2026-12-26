package mft.finance.mapper;

import mft.finance.dto.request.PaymentDtoRequest;
import mft.finance.model.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PaymentMapper extends BaseMapper<Payment, PaymentDtoRequest>{
}
