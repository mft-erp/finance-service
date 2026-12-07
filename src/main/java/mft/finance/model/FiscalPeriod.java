package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "fiscal_period")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class FiscalPeriod {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "close")
    private Boolean close;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "fiscalPeriod")
    private List<JournalEntry> journalEntry;
}
