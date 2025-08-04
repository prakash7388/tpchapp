package com.Zettabolt.tpchapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "region")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Regoin {
    @Id
    @Column(name = "r_regionkey")
    private Integer regionKey;

    @Column(name = "r_name")
    private String name;
}
