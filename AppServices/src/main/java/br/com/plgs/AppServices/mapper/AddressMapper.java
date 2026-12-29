package br.com.plgs.AppServices.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import br.com.plgs.AppServices.model.Address;
import br.com.plgs.AppServices.utils.AddressRequest;
import br.com.plgs.AppServices.utils.AddressResponse;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    AddressMapper INSTANCE = Mappers.getMapper(AddressMapper.class);

    AddressResponse toResponse(Address address);

    @Mapping(target = "customer", ignore = true) 
    Address toEntity(AddressRequest request);
}