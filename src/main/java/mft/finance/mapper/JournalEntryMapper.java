package mft.finance.mapper;

import mft.finance.dto.request.JournalEntryRequest;
import mft.finance.dto.response.JournalEntryResponse;
import mft.finance.model.JournalEntry;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface JournalEntryMapper extends BaseMapper<JournalEntry, JournalEntryRequest, JournalEntryResponse>{
}
