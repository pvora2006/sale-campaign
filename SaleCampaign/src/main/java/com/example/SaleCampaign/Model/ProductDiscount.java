package com.example.SaleCampaign.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "productDiscount")
public class ProductDiscount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pdId;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductList productList;

    @ManyToOne
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;

    private double campaignDiscount;

    public int getPdId() {
        return pdId;
    }

    public void setPdId(int pdId) {
        this.pdId = pdId;
    }

    public ProductList getProductList() {
        return productList;
    }

    public void setProductList(ProductList productList) {
        this.productList = productList;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public double getcampaignDiscount() {
        return campaignDiscount;
    }

    public void setcampaignDiscount(double discount) {
        this.campaignDiscount = discount;
    }
}
