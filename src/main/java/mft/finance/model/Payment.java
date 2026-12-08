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

@Entity
@Table(name = "payments")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "payment_number" , length =  20, nullable = false)
    private String paymentNumber;

    @Enumerated(EnumType.STRING)
    private PaymentType type;

    @Enumerated(EnumType.STRING)
    private TreasuryAccountType treasuryAccountType;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Column(name = "amount" , length =  20, nullable = false)
    private BigDecimal amount;

    @Column(name = "payment_date" , length =  20, nullable = false)
    private LocalDate paymentDate;

    @Column(name = "description" , length =  20)
    private String description;

    @Column(name = "counter_party_payment" , length =  20, nullable = false)
    private String counterPartyPayment;

    @Column(name = "payment_number" , length =  20, nullable = false)
    private Long personId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treasury_account_id" , nullable = false)
    private TreasuryAccount treasuryAccount;

    @OneToOne(fetch = FetchType.LAZY)
    private JournalEntry journalEntry;
}
