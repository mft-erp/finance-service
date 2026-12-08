package mft.finance.service;

import mft.finance.mapper.PaymentMapper;
import mft.finance.model.Payment;
import mft.finance.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PaymentService {
    private PaymentRepository paymentRepository;
    private PaymentMapper paymentMapper;

    public PaymentService(PaymentRepository paymentRepository, PaymentMapper paymentMapper) {
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
    }

    public List<Payment> findAll(){
        return paymentRepository.findAll();
    }
}
