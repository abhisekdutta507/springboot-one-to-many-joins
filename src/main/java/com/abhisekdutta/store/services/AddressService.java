package com.abhisekdutta.store.services;

import com.abhisekdutta.store.dtos.AddressDto;
import com.abhisekdutta.store.mappers.AddressMapper;
import com.abhisekdutta.store.repositories.AddressRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AddressService {
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    public List<AddressDto> findAll() {
        return addressRepository.findAll()
            .stream()
            .map(addressMapper::from)
            .toList();
    }

    public AddressDto findById(Long id) {
        return addressRepository.findById(id)
            .map(addressMapper::from)
            .orElse(null);
    }
}
