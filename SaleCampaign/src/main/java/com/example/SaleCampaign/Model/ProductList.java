package com.example.SaleCampaign.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "productList")
public class ProductList {
    @Id
    private String pId;
    private String productTitle;
    private double maximumRetailPrice;
    private double currentPrice;
    private double discount;
    private int inventoryCount;

    @OneToMany(mappedBy = "productList")
    @JsonIgnore
    private List<ProductDiscount> productDiscounts1;

    @OneToMany(mappedBy = "productList")
    @JsonIgnore
    private List<PriceHistory> priceHistories;

    public String getpId() {
        return pId;
    }

    public void setpId(String pId) {
        this.pId = pId;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public double getMaximumRetailPrice() {
        return maximumRetailPrice;
    }

    public void setMaximumRetailPrice(double maximumRetailPrice) {
        this.maximumRetailPrice = maximumRetailPrice;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getInventoryCount() {
        return inventoryCount;
    }

    public void setInventoryCount(int inventoryCount) {
        this.inventoryCount = inventoryCount;
    }

    public List<ProductDiscount> getProductDiscounts1() {
        return productDiscounts1;
    }

    public void setProductDiscounts1(List<ProductDiscount> productDiscounts1) {
        this.productDiscounts1 = productDiscounts1;
    }

    public List<PriceHistory> getPriceHistories() {
        return priceHistories;
    }

    public void setPriceHistories(List<PriceHistory> priceHistories) {
        this.priceHistories = priceHistories;
    }

}
