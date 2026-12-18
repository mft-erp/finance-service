package mft.finance.service;

import mft.finance.model.FiscalPeriod;
import mft.finance.model.JournalEntryLine;
import mft.finance.repository.JournalEntryLineRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class JournalEntryLineService {
    private final JournalEntryLineRepository journalEntryLineRepository;

    public JournalEntryLineService(JournalEntryLineRepository journalEntryLineRepository) {
        this.journalEntryLineRepository = journalEntryLineRepository;
    }

    @Transactional(readOnly = true)
    public List<JournalEntryLine> findAll() {
        return journalEntryLineRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<JournalEntryLine> findAll(int page, int size, String sortField) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return journalEntryLineRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public JournalEntryLine findById(UUID id) {
        return journalEntryLineRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("JournalEntryLine not found"));
    }

    public JournalEntryLine create(JournalEntryLine journalEntryLine) {
        journalEntryLineRepository.save(journalEntryLine);
        return journalEntryLine;
    }

    public JournalEntryLine update(UUID id, JournalEntryLine journalEntryLine) {
        findById(id);
        journalEntryLineRepository.save(journalEntryLine);
        return journalEntryLine;
    }

    public JournalEntryLine patch(UUID id, JournalEntryLine journalEntryLine) {
        findById(id);
        return journalEntryLineRepository.save(journalEntryLine);
    }

    public void deleteById(UUID id) {
        findById(id);
        journalEntryLineRepository.deleteById(id);
    }
}
