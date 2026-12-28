package mft.finance.mapper;

import mft.finance.model.BaseEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;


public interface BaseMapper<E extends BaseEntity, R , S> {

    E toEntity(R dto);

    S toDto(E entity);

    List<E> toEntityList(List<R> requestList);

    List<S>  toDtoList(List<E> entityList);

    void updateEntity(R request, @MappingTarget E entity);

}
