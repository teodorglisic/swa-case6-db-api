package com.example.case6customerapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class CustomerAddressId implements Serializable {
    private static final long serialVersionUID = 6747022222309020539L;
    @ColumnDefault("1")
    @Column(name = "addrId", nullable = false)
    private Integer addrId;

    @Column(name = "custId", nullable = false)
    private Integer custId;


}