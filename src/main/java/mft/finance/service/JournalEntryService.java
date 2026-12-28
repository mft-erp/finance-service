package mft.finance.service;

import mft.finance.dto.request.JournalEntryRequest;
import mft.finance.dto.response.JournalEntryResponse;
import mft.finance.mapper.JournalEntryMapper;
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
    private final JournalEntryMapper journalEntryMapper;

    public JournalEntryService(JournalEntryRepository journalEntryRepository, JournalEntryMapper journalEntryMapper) {
        this.journalEntryRepository = journalEntryRepository;
        this.journalEntryMapper = journalEntryMapper;
    }

    @Transactional(readOnly = true)
    public List<JournalEntryResponse> findAll() {
        return journalEntryMapper.toDtoList(journalEntryRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Page<JournalEntryResponse> findAll(int page, int size, String sortField) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return journalEntryRepository.findAll(pageable).map(journalEntryMapper::toDto);
    }


    @Transactional(readOnly = true)
    public JournalEntryResponse findById(UUID id) {
        return journalEntryMapper.toDto(getJournalEntry(id));
    }

    public JournalEntryResponse create(JournalEntryRequest request) {
        JournalEntry journalEntry = journalEntryMapper.toEntity(request);
        return journalEntryMapper.toDto(journalEntryRepository.save(journalEntry));
    }

    public JournalEntryResponse update(UUID id, JournalEntryRequest request) {
        JournalEntry journalEntry = getJournalEntry(id);
        journalEntryMapper.updateEntity(request, journalEntry);
        return journalEntryMapper.toDto(journalEntryRepository.save(journalEntry));
    }

    public JournalEntryResponse patch(UUID id, JournalEntryRequest request) {
        return update(id, request);
    }

    public void deleteById(UUID id) {
        journalEntryRepository.delete(getJournalEntry(id));
    }

    private JournalEntry getJournalEntry(UUID id) {
        return journalEntryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("JournalEntry Not Found"));
    }
}
