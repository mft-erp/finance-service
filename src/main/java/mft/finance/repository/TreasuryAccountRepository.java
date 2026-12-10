package mft.finance.repository;

import mft.finance.model.TreasuryAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TreasuryAccountRepository extends JpaRepository<TreasuryAccount, UUID> {
}
