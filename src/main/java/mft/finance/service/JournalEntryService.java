package mft.finance.service;

import mft.finance.model.JournalEntry;
import mft.finance.repository.JournalEntryRepository;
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

    public void deleteById(UUID id) {
        findById(id);
        journalEntryRepository.deleteById(id);
    }
}
