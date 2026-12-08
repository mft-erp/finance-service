package mft.finance.service;

import mft.finance.dto.PaymentDto;
import mft.finance.exception.PaymentNotFoundException;
import mft.finance.mapper.PaymentMapper;
import mft.finance.model.Payment;
import mft.finance.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;

    public PaymentService(PaymentRepository paymentRepository, PaymentMapper paymentMapper) {
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
    }

    public List<PaymentDto> findAll(){
        return paymentMapper.toDtoList(paymentRepository.findAll());
    }

    public Payment findById(Long id) {
        return paymentRepository.findById(id).orElseThrow
                        (() -> new PaymentNotFoundException(id));
    }

    public PaymentDto create(PaymentDto paymentDto) {
        Payment payment = paymentMapper.
                toEntity(paymentDto);
        return paymentMapper.toDto(paymentRepository.save(payment));
    }

    public  PaymentDto update(Long id,PaymentDto paymentDto) {
        Payment payment = findById(id);
        paymentRepository.save(payment);
        paymentDto = paymentMapper.toDto(payment);
        return paymentDto;
    }

    public Payment deleteById(Long id){
        Payment payment = findById(id);
        paymentRepository.delete(payment);
        return  payment;
    }
}
