package br.com.plgs.AppServices.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import br.com.plgs.AppServices.model.Services;
import br.com.plgs.AppServices.utils.ServicesRequest;
import br.com.plgs.AppServices.utils.ServicesResponse;

@Mapper(componentModel = "spring")
public interface ServicesMapper {

    ServicesMapper INSTANCE = Mappers.getMapper(ServicesMapper.class);

    @Mapping(target = "customerName", source = "customer.name")
    @Mapping(target = "addressId", source = "address.id")
    @Mapping(target = "addressDetails", expression = "java(service.getAddress().getAddress() + \", \" + "
    		+ "service.getAddress().getNumberResidence() + \", \" + service.getAddress().getDistrict() + \", \" + "
    		+ "service.getAddress().getComplement() + \", \" + service.getAddress().getZipCode() + \", \" + "
    		+ "service.getAddress().getCity() + \"-\" + service.getAddress().getState())")
    ServicesResponse toResponse(Services service);

    @Mapping(target = "customer", ignore = true) 
    @Mapping(target = "address", ignore = true) 
    @Mapping(target = "dueDate", expression = "java(request.getServiceDate().plusDays(7))") 
    Services toEntity(ServicesRequest request);
}