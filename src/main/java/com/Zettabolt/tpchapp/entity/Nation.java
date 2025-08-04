package com.Zettabolt.tpchapp.entity;

import javax.swing.plaf.synth.Region;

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
@Table(name = "nation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Nation {
    @Id
    @Column(name = "n_nationkey")
    private Integer nationKey;

    @Column(name = "n_name")
    private String name;

    @ManyToOne
    @JoinColumn(name = "n_regionkey")
    private Region region;
}
