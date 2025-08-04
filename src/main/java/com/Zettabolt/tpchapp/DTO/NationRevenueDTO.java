package com.Zettabolt.tpchapp.DTO;


import java.math.BigDecimal;

public class NationRevenueDTO {
    private String nationName;
    private BigDecimal revenue;

    public NationRevenueDTO(String nationName, BigDecimal revenue) {
        this.nationName = nationName;
        this.revenue = revenue;
    }
    // getters/setters

	public String getNationName() {
		return nationName;
	}

	public void setNationName(String nationName) {
		this.nationName = nationName;
	}

	public BigDecimal getRevenue() {
		return revenue;
	}

	public void setRevenue(BigDecimal revenue) {
		this.revenue = revenue;
	}
    
}
