package mft.finance.service;

import jakarta.validation.Valid;
import mft.finance.dto.request.PaymentRequest;
import mft.finance.dto.response.PaymentResponse;
import mft.finance.enums.PaymentStatus;
import mft.finance.exception.PaymentNotFoundException;
import mft.finance.mapper.PaymentMapper;
import mft.finance.model.Payment;
import mft.finance.model.TreasuryAccount;
import mft.finance.repository.JournalEntryRepository;
import mft.finance.repository.PaymentRepository;
import mft.finance.repository.TreasuryAccountRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final TreasuryAccountRepository treasuryAccountRepository;
    private final JournalEntryRepository journalEntryRepository;

    public PaymentService(PaymentRepository paymentRepository, PaymentMapper paymentMapper, TreasuryAccountRepository treasuryAccountRepository, JournalEntryRepository journalEntryRepository) {
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
        this.treasuryAccountRepository = treasuryAccountRepository;
        this.journalEntryRepository = journalEntryRepository;
    }

    @Transactional(readOnly = true)
    public List<PaymentResponse> findAll(){
        return paymentMapper.toDtoList(paymentRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Page<PaymentResponse> findAll(int page, int size, String sortField){
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return paymentRepository.findAll(pageable).map(paymentMapper::toDto);
    }

    @Transactional(readOnly = true)
    public PaymentResponse findById(UUID id) {
        return paymentMapper.toDto(getPayment(id));
    }

    public PaymentResponse create(PaymentRequest request) {
        Payment payment = paymentMapper.toEntity(request);
        payment.setStatus(PaymentStatus.CONFIRM);
        setRelations(payment,request);
        return  paymentMapper.toDto(paymentRepository.save(payment));
    }

    public  PaymentResponse update(UUID id, @Valid PaymentRequest request) {
        Payment payment = getPayment(id);
        paymentMapper.updateEntity(request,payment);
        setRelations(payment,request);
        return   paymentMapper.toDto(paymentRepository.save(payment));
    }

    public PaymentResponse patch(UUID id, PaymentRequest request) {
        return update(id, request);
    }

    public void deleteById(UUID id){
        paymentRepository.delete(getPayment(id));

    }

    private Payment getPayment(UUID id){
        return paymentRepository.findById(id).orElseThrow
                (() -> new PaymentNotFoundException(String.valueOf(id)));
    }

    private void setRelations(Payment payment, PaymentRequest request){
        payment.setTreasuryAccount(treasuryAccountRepository.findById(request.getTreasuryAccountId())
                .orElseThrow(() -> new RuntimeException("TreasuryAccount not found")));
        payment.setJournalEntries(journalEntryRepository.findById(request.getJournalEntryId())
                .orElseThrow(() -> new  RuntimeException("JournalEntry not found")));
    }
}
