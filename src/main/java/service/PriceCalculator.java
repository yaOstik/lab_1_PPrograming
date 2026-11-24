package main.java.service;

import main.java.model.CorporateClient;
import main.java.model.MasterTier;
import main.java.model.Parts;
import main.java.model.Staff;

import java.math.BigDecimal;
import java.util.List;

public class PriceCalculator {
    public static BigDecimal calculateTotalPrice(List<Parts> part, Staff staff){
        if (part == null || staff == null){
            throw new IllegalArgumentException("main.java.model.Parts and stuff cant be null");
        }
        BigDecimal partPrice = part.stream()
                .map(Parts::getPartPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal laborCost = calculateLaborCost(staff.getTier());
        BigDecimal totalPrice = partPrice.add(laborCost);

        if (totalPrice.compareTo(BigDecimal.valueOf(50000)) > 0) {
            totalPrice = totalPrice.multiply(new BigDecimal("0.9"));
        }
        return totalPrice;
    }
    public static BigDecimal calculateTotalPrice(List<Parts> part, Staff staff, CorporateClient corporateClient){
        BigDecimal basePrice = calculateTotalPrice(part, staff);
        if (corporateClient != null){
            return corporateClient.applyDiscount(basePrice);
        } else return basePrice;
    }

    private static BigDecimal calculateLaborCost(MasterTier tier) {
        switch (tier) {
            case MasterTier.Junior:
                return new BigDecimal("5000.00");
            case MasterTier.Middle:
                return new BigDecimal("10000.00");
            case MasterTier.Master:
                return new BigDecimal("15000.00");
            case MasterTier.GrandMaster:
                return new BigDecimal("20000.00");
            default:
                throw new IllegalArgumentException("Your maister tier cant be unknown or null");
        }
    }

}