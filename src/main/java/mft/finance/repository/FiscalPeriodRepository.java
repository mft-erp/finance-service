package mft.finance.repository;

import mft.finance.model.FiscalPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FiscalPeriodRepository extends JpaRepository<FiscalPeriod, Long> {
}
