package mft.finance.mapper;

import mft.finance.dto.JournalEntryDto;
import mft.finance.model.JournalEntry;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface JournalEntryMapper extends BaseMapper<JournalEntry, JournalEntryDto>{
    JournalEntry toEntity(JournalEntryDto journalEntryDto);
}
