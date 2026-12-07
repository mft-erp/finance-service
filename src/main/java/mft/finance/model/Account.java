package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Table(name = "accounts")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", length = 50, nullable = false)
    private String code;

    @Column(name = "name", length = 10, nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    @Column(name = "active")
    private Boolean active;

    @OneToOne(fetch = FetchType.LAZY, mappedBy = "ledgerAccount")
    private TreasuryAccount treasuryAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Account parent;

    @OneToMany(mappedBy = "parent")
    private List<Account> children;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "account")
    private List<JournalEntryLine> journalEntryLines;
}
