package mft.finance.service;

import mft.finance.model.JournalEntry;
import mft.finance.repository.JournalEntryRepository;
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
public class JournalEntryService {
    private final JournalEntryRepository journalEntryRepository;

    public JournalEntryService(JournalEntryRepository journalEntryRepository) {
        this.journalEntryRepository = journalEntryRepository;
    }

    @Transactional(readOnly = true)
    public List<JournalEntry> findAll() {
        return journalEntryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<JournalEntry> findAll(int page, int size, String sortField) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return journalEntryRepository.findAll(pageable);
    }


    @Transactional(readOnly = true)
    public JournalEntry findById(UUID id) {
        return journalEntryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("JournalEntry not found"));
    }

    public JournalEntry create(JournalEntry journalEntry) {
        journalEntryRepository.save(journalEntry);
        return journalEntry;
    }

    public JournalEntry update(UUID id, JournalEntry journalEntry) {
        findById(id);
        journalEntryRepository.save(journalEntry);
        return journalEntry;
    }

    public JournalEntry patch(UUID id, JournalEntry journalEntry) {
        findById(id);
        return journalEntryRepository.save(journalEntry);
    }

    public void deleteById(UUID id) {
        findById(id);
        journalEntryRepository.deleteById(id);
    }
}
