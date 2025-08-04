package com.Zettabolt.tpchapp.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
    @Id
    @Column(name = "o_orderkey")
    private Integer orderKey;

    @ManyToOne
    @JoinColumn(name = "o_custkey")
    private Customer customer;

    @Column(name = "o_orderdate")
    private LocalDate orderDate;
}

