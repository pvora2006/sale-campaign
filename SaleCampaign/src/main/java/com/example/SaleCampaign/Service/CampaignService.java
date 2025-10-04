package com.example.SaleCampaign.Service;

import com.example.SaleCampaign.Model.Campaign;
import com.example.SaleCampaign.Model.PriceHistory;
import com.example.SaleCampaign.Model.ProductDiscount;
import com.example.SaleCampaign.Model.ProductList;
import com.example.SaleCampaign.Repository.CampaignRepository;
import com.example.SaleCampaign.Repository.PriceHistoryRepository;
import com.example.SaleCampaign.Repository.ProductListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class CampaignService {

    @Autowired
    CampaignRepository campaignRepository;

    @Autowired
    ProductListRepository productListRepository;

    @Autowired
    PriceHistoryRepository priceHistoryRepository;


    public void saveCampaign(Campaign campaign){
        for (ProductDiscount pd: campaign.getProductDiscounts2()){
            pd.setCampaign(campaign);

            String pId = pd.getProductList().getpId();
            ProductList product = productListRepository.findById(pId).orElseThrow(() ->
                    new RuntimeException("Product with ID " + pId + " not found"));
            pd.setProductList(product);
        }
        campaignRepository.save(campaign);
    }


    @Scheduled(cron = "00 43 17 * * ?")
    @Transactional
    public void campaignStart(){
        List<Campaign> campaigns = campaignRepository.findAll();

        LocalDate today = LocalDate.of(2025, 9, 26);

        for (Campaign campaign: campaigns){
            if (campaign.getStartDate().isEqual(today)){
                List<ProductDiscount> productDiscounts = campaign.getProductDiscounts2();

                for (ProductDiscount productDiscount: productDiscounts){
                    ProductList productList = productDiscount.getProductList();

                    double oldPrice = productList.getCurrentPrice();
                    double newPrice = productList.getCurrentPrice() - (
                            productList.getCurrentPrice() * (productDiscount.getcampaignDiscount() / 100));

                    productList.setCurrentPrice(newPrice);

                    PriceHistory history = new PriceHistory();
                    history.setProductList(productList);
                    history.setOldPrice(oldPrice);
                    history.setNewPrice(newPrice);
                    history.setDate(today);
                    history.setReason("Campaign Started: " + campaign.getCampaignName());
                    history.setCamDiscount(productDiscount.getcampaignDiscount());

                    priceHistoryRepository.save(history);
                }
            }
        }
    }

    @Scheduled(cron = "00 48 17 * * ?")
    @Transactional
    public void campaignEnd(){
        List<Campaign> campaigns = campaignRepository.findAll();

        LocalDate today = LocalDate.of(2025, 9, 27);

        for (Campaign campaign: campaigns){
            if (campaign.getEndDate().isEqual(today)){
                List<ProductDiscount> productDiscounts = campaign.getProductDiscounts2();

                for (ProductDiscount productDiscount: productDiscounts){
                    ProductList productList = productDiscount.getProductList();

                    double oldPrice = productList.getCurrentPrice();
                    double newPrice = productList.getCurrentPrice() / (
                            (100 - productDiscount.getcampaignDiscount())/ 100);

                    productList.setCurrentPrice(newPrice);

                    PriceHistory history = new PriceHistory();
                    history.setProductList(productList);
                    history.setOldPrice(oldPrice);
                    history.setNewPrice(newPrice);
                    history.setDate(today);
                    history.setReason("Campaign Ended: " + campaign.getCampaignName());
                    history.setCamDiscount(productDiscount.getcampaignDiscount());

                    priceHistoryRepository.save(history);
                }
            }
        }
    }

}
