package mft.finance.mapper;

import mft.finance.dto.JournalEntryLineDto;
import mft.finance.model.JournalEntryLine;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface JournalEntryLineMapper extends BaseMapper<JournalEntryLine, JournalEntryLineDto>{
    JournalEntryLine toEntity(JournalEntryLineDto dto);
}
