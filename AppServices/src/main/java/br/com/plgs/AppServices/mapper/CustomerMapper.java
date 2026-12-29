package br.com.plgs.AppServices.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import br.com.plgs.AppServices.model.Customer;
import br.com.plgs.AppServices.utils.CustomerRequest;
import br.com.plgs.AppServices.utils.CustomerResponse;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    @Mapping(target = "addresses", source = "addresses")
    CustomerResponse toResponse(Customer customer);

    @Mapping(target = "addresses", ignore = true)
    Customer toEntity(CustomerRequest request);
}