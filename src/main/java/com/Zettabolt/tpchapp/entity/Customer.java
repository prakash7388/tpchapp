package com.Zettabolt.tpchapp.entity;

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
@Table(name = "customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @Column(name = "c_custkey")
    private Integer custKey;

    @ManyToOne
    @JoinColumn(name = "c_nationkey")
    private Nation nation;

	public Object getNation() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setNation(Object nation2) {
		// TODO Auto-generated method stub
		
	}
}

