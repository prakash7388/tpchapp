package com.Zettabolt.tpchapp.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "lineitem")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lineitem {
    @EmbeddedId
    private LineitemId id;

    @ManyToOne
    @MapsId("orderKey")
    @JoinColumn(name = "l_orderkey", insertable = false, updatable = false)
    private Orders order;

    @ManyToOne
    @JoinColumn(name = "l_suppkey")
    private Supplier supplier;

    @Column(name = "l_extendedprice")
    private BigDecimal extendedPrice;

    @Column(name = "l_discount")
    private BigDecimal discount;
}

