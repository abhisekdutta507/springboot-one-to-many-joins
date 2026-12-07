package com.abhisekdutta.store.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "addresses", schema = "store")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "flat", length = 64)
    private String flat;

    @Column(name = "street", length = 256)
    private String street;

    @Column(name = "state", nullable = false, length = 64)
    private String state;

    @Column(name = "city", nullable = false, length = 64)
    private String city;

    @Column(name = "pincode", nullable = false, length = 8)
    private String pincode;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}