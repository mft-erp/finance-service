package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import mft.finance.enums.JournalStatus;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "journalEntry")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class JournalEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entry_number", length = 20, nullable = false)
    private String entryNumber;

    @Column(name = "entry_date", nullable = false)
    private LocalDate entryDate;

    @Column(name = "description", length = 50, nullable = false)
    private String description;

    @Column(name = "created_by_user_id")
    private Long createdByUserId;

    @Enumerated(EnumType.STRING)
    private JournalStatus status;

    @Column(name = "source_service", nullable = false)
    private String sourceService;


    @Column(name = "source_reference_id", nullable = false)
    private Long sourceReferenceId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fiscal_period", nullable = false)
    private FiscalPeriod fiscalPeriod;

    @OneToOne(fetch = FetchType.LAZY)
    private Payment payment;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reversal_of_id", unique = true)
    private JournalEntry reversalOf;

    @OneToOne(mappedBy = "reversalOf")
    @JoinColumn(name = "reversed_by", unique = true)
    private JournalEntry reversedBy;

    @OneToMany(mappedBy = "journalEntry", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<JournalEntryLine> journalEntryLines;

    //این متد کمکی سطر را به سند اضافه میکند و هر دو طرف رابطه را پر میکند
//    public void addLine(JournalEntryLine journalEntryLine) {
//        journalEntryLines.add(journalEntryLine);
//        journalEntryLine.setJournalEntry(this);
}

