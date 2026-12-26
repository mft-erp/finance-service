package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.PaymentMethod;
import mft.finance.enums.PaymentStatus;
import mft.finance.enums.PaymentType;
import mft.finance.enums.TreasuryAccountType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "payments")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Payment extends BaseEntity {
    @Column(name = "payment_number" , length =  20 , nullable = false , unique = true)
    private String paymentNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_type" , nullable = false)
    private PaymentType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "treasury_account_type" , nullable = false)
    private TreasuryAccountType treasuryAccountType;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method" , nullable = false)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status" , nullable = false)
    private PaymentStatus status;

    @Column(name = "amount" , precision = 20 ,scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "payment_date" , length =  20, nullable = false)
    private LocalDate paymentDate;

    @Column(name = "description" , length =  100)
    private String description;

    @Column(name = "counter_party_payment" , length =  20, nullable = false)
    private String counterPartyPayment;

    @Column(name = "person_id" , length =  20, nullable = false)
    private UUID personId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treasury_account_id" , nullable = false)
    private TreasuryAccount treasuryAccount;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "journal_entries_id")
    private JournalEntry journalEntries;
}
