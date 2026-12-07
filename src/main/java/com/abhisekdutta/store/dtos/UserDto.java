package com.abhisekdutta.store.dtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Set;

/**
 * DTO for {@link com.abhisekdutta.store.entities.User}
 */
public record UserDto(Long id, String firstName, String lastName, LocalDate dob,
                      Set<AddressDto> addresses) implements Serializable {
}