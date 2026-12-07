package com.abhisekdutta.store.dtos;

import java.io.Serializable;

/**
 * DTO for {@link com.abhisekdutta.store.entities.Address}
 */
public record AddressDto(Long id, String flat, String street, String state, String city,
                         String pincode) implements Serializable {
}