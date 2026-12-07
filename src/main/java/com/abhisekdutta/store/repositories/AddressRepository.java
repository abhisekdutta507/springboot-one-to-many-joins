package com.abhisekdutta.store.repositories;

import com.abhisekdutta.store.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
