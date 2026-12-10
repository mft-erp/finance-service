package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.dto.PaymentDto;
import mft.finance.enums.PaymentMethod;
import mft.finance.enums.PaymentStatus;
import mft.finance.enums.PaymentType;
import mft.finance.enums.TreasuryAccountType;
import mft.finance.model.Payment;
import mft.finance.service.PaymentService;
import mft.finance.service.TreasuryAccountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

@Controller
@RequestMapping("payments")
public class PaymentController {
    private final PaymentService paymentService;
    private final TreasuryAccountService treasuryAccountService;

    public PaymentController(PaymentService paymentService, TreasuryAccountService treasuryAccountService) {
        this.paymentService = paymentService;
        this.treasuryAccountService = treasuryAccountService;
    }

    @ModelAttribute("paymentMethod")
    public PaymentMethod[] getMethod(){return PaymentMethod.values();};

    @ModelAttribute("paymentStatus")
    public PaymentStatus[] getStatus(){return PaymentStatus.values();};

    @ModelAttribute("paymentType")
    public PaymentType[] getType(){return PaymentType.values();};

    @ModelAttribute("treasuryAccounts")
    public TreasuryAccountType[] getAccountType(){return TreasuryAccountType.values();}

    @GetMapping
    public String payment(Model model){
        model.addAttribute("payments", paymentService.findAll());
        return  "payments/list";
    }

    @GetMapping("/new")
    public  String showCreateForm(Model model){
        model.addAttribute("payment",new PaymentDto());
        prepareForm(model,null);
        return  "payments/form";
    }

    @PostMapping
    public String createPayment(@Valid @ModelAttribute("payment") PaymentDto paymentDto, Model model ,BindingResult bindingResult, RedirectAttributes redirectAttributes){
        if (bindingResult.hasErrors()){
            prepareForm(model,null);
            return  "payments/form";
        }
        Payment payment =  mapToEntity(paymentDto);
        paymentService.create(payment);
        redirectAttributes.addFlashAttribute("successMessage", "Payment created successfully");
        return   "redirect:/payments";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable UUID id, Model model){
        Payment payment = paymentService.findById(id);
        model.addAttribute("payment",mapToDto(payment));
        prepareForm(model,id);
        return   "payments/form";
    }

    @PutMapping("/{id}")
    public String editPayment(@PathVariable UUID id,
                              @Valid @ModelAttribute("payment") PaymentDto paymentDto,
                              Model model,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes){
        if (bindingResult.hasErrors()){
            prepareForm(model,id);
            return   "payments/form";
        }
        paymentService.findById(id);
        Payment payment =  mapToEntity(paymentDto);
        paymentService.update(id, payment);
        redirectAttributes.addFlashAttribute("successMessage", "Payment updated successfully");
        return    "redirect:/payments";
    }

    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable UUID id,RedirectAttributes redirectAttributes){
        paymentService.deleteById(id);
        paymentService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Payment deleted successfully");
        return    "redirect:/payments";
    }

    public void prepareForm(Model model,UUID id){
        model.addAttribute("isEdit",id!=null);
        model.addAttribute("paymentId",id);
        model.addAttribute("pageTitle", (id==null) ? "Create" : "Edit");
    }

    private Payment mapToEntity(PaymentDto dto) {
        Payment payment = new Payment();
        payment.setPaymentNumber(dto.getPaymentNumber());
        payment.setType(PaymentType.valueOf(String.valueOf(dto.getType())));
        payment.setMethod(PaymentMethod.valueOf(String.valueOf(dto.getMethod())));
        payment.setAmount(dto.getAmount());
        payment.setPaymentDate(dto.getPaymentDate());
        payment.setPersonId(dto.getPersonId());
        payment.setCounterPartyPayment(dto.getCounterPartyPayment());
        payment.setDescription(dto.getDescription());
        if (dto.getStatus() != null) {
            payment.setStatus(PaymentStatus.valueOf(String.valueOf(dto.getStatus())));
        }

        if (dto.getTreasuryAccountId() != null) {
            payment.setTreasuryAccount(treasuryAccountService.findById(dto.getTreasuryAccountId()));
        }
        return payment;
    }

    private PaymentDto mapToDto(Payment entity) {
        PaymentDto dto = new PaymentDto();
        dto.setPaymentNumber(entity.getPaymentNumber());
        dto.setType(entity.getType() != null ? PaymentType.valueOf(entity.getType().name()) : null);
        dto.setMethod(entity.getMethod() != null ? PaymentMethod.valueOf(entity.getMethod().name()) : null);
        dto.setAmount(entity.getAmount());
        dto.setPaymentDate(entity.getPaymentDate());
        dto.setPersonId(entity.getPersonId());
        dto.setCounterPartyPayment(entity.getCounterPartyPayment());
        dto.setDescription(entity.getDescription());
        dto.setStatus(entity.getStatus() != null ? PaymentStatus.valueOf(entity.getStatus().name()) : null);

        if (entity.getTreasuryAccount() != null) {
            dto.setTreasuryAccountId(entity.getTreasuryAccount().getId());
        }
        return dto;
    }
}
