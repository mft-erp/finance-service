package mft.finance.mapper;

import mft.finance.dto.PaymentDto;
import mft.finance.model.Payment;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface PaymentMapper extends BaseMapper<Payment , PaymentDto>{

    Payment toEntity(PaymentDto paymentDto);

}
