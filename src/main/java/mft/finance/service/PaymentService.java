package mft.finance.service;

import jakarta.validation.Valid;
import mft.finance.dto.PaymentDto;
import mft.finance.exception.PaymentNotFoundException;
import mft.finance.model.Payment;
import mft.finance.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Transactional(readOnly = true)
    public List<Payment> findAll(){
        return paymentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Payment findById(UUID id) {
        return paymentRepository.findById(id).orElseThrow
                        (() -> new PaymentNotFoundException(String.valueOf(id)));
    }

    public Payment create(Payment payment) {
        paymentRepository.save(payment);
        return payment;
    }

    public  Payment update(UUID id, @Valid Payment payment) {
        findById(id);
        paymentRepository.save(payment);
        return  payment;
    }

    public Payment deleteById(UUID id){
        Payment payment = findById(id);
        paymentRepository.delete(payment);
        return  payment;
    }
}
