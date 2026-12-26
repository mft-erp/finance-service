package mft.finance.mapper;

import mft.finance.dto.request.JournalEntryLineDtoRequest;
import mft.finance.model.JournalEntryLine;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface JournalEntryLineMapper extends BaseMapper<JournalEntryLine, JournalEntryLineDtoRequest>{
}
