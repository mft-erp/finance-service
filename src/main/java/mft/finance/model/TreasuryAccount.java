package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.TreasuryAccountType;

import java.util.List;

@Entity
@Table(name = "treasury_accounts")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class TreasuryAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TreasuryAccountType type;

    @Column(name = "account_number", length = 20, nullable = false)
    private String accountNumber;

    @Column(name = "active")
    private Boolean active;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "treasuryAccount")
    private List<Payment> payments;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ledger_account_id", nullable = false, unique = true)
    private Account ledgerAccount;
}
