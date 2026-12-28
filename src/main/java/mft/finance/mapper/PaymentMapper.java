package mft.finance.mapper;

import mft.finance.dto.request.PaymentRequest;
import mft.finance.dto.response.PaymentResponse;
import mft.finance.model.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface PaymentMapper extends BaseMapper<Payment, PaymentRequest, PaymentResponse>{

    @Override
    @Mapping(target = "treasuryAccountId" ,source = "treasuryAccount.id")
    @Mapping(target = "treasuryAccountNumber" ,source = "treasuryAccount.accountNumber")
    @Mapping(target = "journalEntryId" ,source = "journalEntries.id")
    PaymentResponse toDto(Payment entity);
}
