package mft.finance.mapper;

import mft.finance.dto.request.JournalEntryLineRequest;
import mft.finance.dto.response.JournalEntryLineResponse;
import mft.finance.model.JournalEntryLine;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface JournalEntryLineMapper extends BaseMapper<JournalEntryLine, JournalEntryLineRequest, JournalEntryLineResponse>{
}
