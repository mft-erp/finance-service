package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.AccountType;

import java.util.List;

@Entity
@Table(name = "accounts")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Account extends BaseEntity {

    @Column(name = "code", length = 50, nullable = false , unique = true)
    private String code;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name="account_type" , nullable = false)
    private AccountType accountType;

    @Column(name = "is_active")
    private boolean active;

    @OneToOne(mappedBy = "ledgerAccount")
    private TreasuryAccount treasuryAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Account parent;

    @OneToMany(mappedBy = "parent")
    private List<Account> children;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "account")
    private List<JournalEntryLine> journalEntryLines;
}
