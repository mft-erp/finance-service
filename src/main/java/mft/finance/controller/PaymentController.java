package mft.finance.controller;

import jakarta.validation.Valid;
import mft.finance.dto.request.PaymentDtoRequest;
import mft.finance.enums.PaymentMethod;
import mft.finance.enums.PaymentStatus;
import mft.finance.enums.PaymentType;
import mft.finance.model.Payment;
import mft.finance.model.TreasuryAccount;
import mft.finance.service.PaymentService;
import mft.finance.service.TreasuryAccountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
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
    public PaymentMethod[] getMethod() {
        return PaymentMethod.values();
    }


    @ModelAttribute("paymentStatus")
    public PaymentStatus[] getStatus() {
        return PaymentStatus.values();
    }

    @ModelAttribute("paymentType")
    public PaymentType[] getType() {
        return PaymentType.values();
    }

//    @ModelAttribute("treasuryAccounts")
//    public TreasuryAccountType[] getAccounts() {return TreasuryAccountType.values();}


    @ModelAttribute("treasuryAccounts")
    public List<TreasuryAccount> getTreasuryAccounts() {
        return treasuryAccountService.findAll();
    }

    @GetMapping
    public String payment(Model model) {
        model.addAttribute("payments", paymentService.findAll());
        return "payments/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("payment", new PaymentDtoRequest());
        prepareForm(model, null);
        return "payments/form";
    }

    @PostMapping
    public String createPayment(
            @Valid @ModelAttribute("payment") PaymentDtoRequest paymentDto,
            Model model,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, null);
            return "payments/form";
        }
        Payment payment = ToEntity(paymentDto);
        paymentService.create(payment);
        redirectAttributes.addFlashAttribute("successMessage", "Payment created successfully");
        return "redirect:/payments";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable UUID id, Model model) {
        Payment payment = paymentService.findById(id);
        model.addAttribute("payment", payment);
        prepareForm(model, id);
        return "payments/form";
    }

    @PutMapping("/{id}")
    public String editPayment(@PathVariable UUID id,
                              @Valid @ModelAttribute("payment") Payment payment,
                              Model model,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, id);
            return "payments/form";
        }
        paymentService.update(id, payment);
        redirectAttributes.addFlashAttribute("successMessage", "Payment updated successfully");
        return "redirect:/payments";
    }

    @GetMapping("/{id}/delete")
    public String deletePayment(@PathVariable UUID id, Model model) {
        model.addAttribute("payment", paymentService.findById(id));
        return "payments/delete";
    }

    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable UUID id, RedirectAttributes redirectAttributes) {
        paymentService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Payment deleted successfully");
        return "redirect:/payments";
    }

    public void prepareForm(Model model, UUID id) {
        model.addAttribute("isEdit", id != null);
        model.addAttribute("paymentId", id);
        model.addAttribute("pageTitle", (id == null) ? "Create" : "Edit");
    }

    private Payment ToEntity(PaymentDtoRequest dto) {
        return Payment.builder()
                .paymentNumber(dto.getPaymentNumber())
                .type(dto.getType())
                .treasuryAccountType(dto.getTreasuryAccountType())
                .method(dto.getMethod())
//                .status(dto.getStatus())
                .amount(dto.getAmount())
                .paymentDate(dto.getPaymentDate())
                .description(dto.getDescription())
                .counterPartyPayment(dto.getCounterPartyPayment())
                .personId(dto.getPersonId())
//                .treasuryAccount(dto.getTreasuryAccount())
//                .journalEntry(dto.getJournalEntry())
                .build();
    }

    private PaymentDtoRequest ToDto(Payment entity) {
        return PaymentDtoRequest.builder()
                .paymentNumber(entity.getPaymentNumber())
                .type(entity.getType())
                .treasuryAccountType(entity.getTreasuryAccountType())
                .method(entity.getMethod())
//                .status(entity.getStatus())
                .amount(entity.getAmount())
                .paymentDate(entity.getPaymentDate())
                .description(entity.getDescription())
                .counterPartyPayment(entity.getCounterPartyPayment())
                .personId(entity.getPersonId())
//                .treasuryAccount(entity.getTreasuryAccount())
//                .journalEntry(entity.getJournalEntry())
                .build();
    }
}
