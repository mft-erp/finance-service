package mft.finance.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "fiscal_period")
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class FiscalPeriod extends  BaseEntity {

    @Column(name = "fiscal_name" , length =  100, nullable = false)
    private String fiscalName;

    @Column(name = "start_date" , nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date" , nullable = false)
    private LocalDate endDate;

    @Column(name = "is_close" , nullable = false)
    private boolean close;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "fiscalPeriod")
    private List<JournalEntry> journalEntries;
}
