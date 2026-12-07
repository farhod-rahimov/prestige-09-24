package com.prestige.models.order;

import com.prestige.models.Product;
import com.prestige.models.Sales;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderGroup {

    private Integer id;

    private String name;

    private BigDecimal totalSumSupplierCurrency;

    private BigDecimal totalSumUsd;

    private BigDecimal usdSupplierCurrencyRate;

    private String notes;

    public OrderGroup(OrderGroup group) {

        if (group != null) {
            this.id = group.getId();
            this.name = group.getName();
            this.totalSumSupplierCurrency = group.getTotalSumSupplierCurrency();
            this.totalSumUsd = group.getTotalSumUsd();
            this.usdSupplierCurrencyRate = group.getUsdSupplierCurrencyRate();
            this.notes = group.getNotes();
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        OrderGroup other = (OrderGroup)obj;
        return  Objects.equals(id, other.id) &&
                Objects.equals(name, other.name) &&
                Objects.equals(totalSumSupplierCurrency, other.totalSumSupplierCurrency) &&
                Objects.equals(totalSumUsd, other.totalSumUsd) &&
                Objects.equals(usdSupplierCurrencyRate, other.usdSupplierCurrencyRate) &&
                Objects.equals(notes, other.notes);
    }

}
