package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.EntrySide;

import java.math.BigDecimal;

@Entity
@Table(name = "journal_entry_line")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class JournalEntryLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "amount", length = 100, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private EntrySide side;

    @Column(name = "description", length = 100, nullable = false)
    private String description;

    @Column(name = "department_id", length = 30, nullable = false)
    private Long departmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    private Account account;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "journal_entry_id", nullable = false)
    private JournalEntry journalEntry;


}
