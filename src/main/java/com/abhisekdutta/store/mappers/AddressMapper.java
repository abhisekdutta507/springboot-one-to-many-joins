package com.abhisekdutta.store.mappers;

import com.abhisekdutta.store.dtos.AddressDto;
import com.abhisekdutta.store.entities.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressDto from(Address address);
}
