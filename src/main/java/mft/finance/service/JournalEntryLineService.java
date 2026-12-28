package mft.finance.service;

import mft.finance.dto.request.JournalEntryLineRequest;
import mft.finance.dto.response.JournalEntryLineResponse;
import mft.finance.mapper.JournalEntryLineMapper;
import mft.finance.mapper.JournalEntryMapper;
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
    private final JournalEntryMapper journalEntryMapper;
    private final JournalEntryLineMapper journalEntryLineMapper;

    public JournalEntryLineService(JournalEntryLineRepository journalEntryLineRepository, JournalEntryMapper journalEntryMapper, JournalEntryLineMapper journalEntryLineMapper) {
        this.journalEntryLineRepository = journalEntryLineRepository;
        this.journalEntryMapper = journalEntryMapper;
        this.journalEntryLineMapper = journalEntryLineMapper;
    }

    @Transactional(readOnly = true)
    public List<JournalEntryLineResponse> findAll() {
        return journalEntryLineMapper.toDtoList(journalEntryLineRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Page<JournalEntryLineResponse> findAll(int page, int size, String sortField) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortField));
        return journalEntryLineRepository.findAll(pageable).map(journalEntryLineMapper::toDto);
    }

    @Transactional(readOnly = true)
    public JournalEntryLineResponse findById(UUID id) {
        return journalEntryLineMapper.toDto(getJournalEntryLine(id));
    }

    public JournalEntryLineResponse create(JournalEntryLineRequest request) {
        JournalEntryLine journalEntryLine = journalEntryLineMapper.toEntity(request);
        return journalEntryLineMapper.toDto(journalEntryLineRepository.save(journalEntryLine));
    }

    public JournalEntryLineResponse update(UUID id, JournalEntryLineRequest request) {
        JournalEntryLine journalEntryLine = getJournalEntryLine(id);
        journalEntryLineMapper.updateEntity(request, journalEntryLine);
        return journalEntryLineMapper.toDto(journalEntryLineRepository.save(journalEntryLine));
    }

    public JournalEntryLineResponse patch(UUID id, JournalEntryLineRequest request) {
        return update(id, request);
    }

    public void deleteById(UUID id) {
        journalEntryLineRepository.delete(getJournalEntryLine(id));
    }

    private JournalEntryLine getJournalEntryLine(UUID id) {
        return journalEntryLineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Journal Entry Line Not Found"));

    }
}
