package com.Zettabolt.tpchapp.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LineitemId implements Serializable {
    @Column(name = "l_orderkey")
    private Integer orderKey;

    @Column(name = "l_linenumber")
    private Integer lineNumber;
}

