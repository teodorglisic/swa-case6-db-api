package com.example.case6customerapi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "customerAddress")
public class CustomerAddress {
    @EmbeddedId
    private CustomerAddressId id;

    @MapsId("custId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "custId", nullable = false)
    @JsonIgnore
    private Customer cust;

    @Column(name = "street")
    private String street;

    @Column(name = "town")
    private String town;

    @Column(name = "zip", length = 128)
    private String zip;

    @ColumnDefault("'shipping'")
    @Lob
    @Column(name = "type")
    private String type;

    @Lob
    @Column(name = "comment")
    private String comment;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "createdOn")
    private Instant createdOn;


}