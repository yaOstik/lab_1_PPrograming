package main.java.model;

import java.math.BigDecimal;

public class CorporateClient {
    private String companyName;
    private String phoneNumber;
    private BigDecimal discountRate;

    public CorporateClient(String companyName, String phoneNumber, BigDecimal discountRate) {
        if (companyName == null || companyName.isBlank()) {
            throw new IllegalArgumentException("Company name cannot be null or empty");
        }
        if (discountRate == null || discountRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Discount rate cannot be negative");
        }

        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.discountRate = discountRate;
    }

    // Метод для застосування знижки до ціни замовлення
    public BigDecimal applyDiscount(BigDecimal originalPrice) {
        if (originalPrice == null) {
            return BigDecimal.ZERO;
        }
        // Множимо початкову ціну на коефіцієнт знижки (наприклад, 1000 * 0.85 = 850)
        return originalPrice.multiply(discountRate);
    }

    public String getCompanyName() {
        return companyName;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }

    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    @Override
    public String toString() {
        return "Corporate main.java.model.Client: " + companyName  + ", Discount rate: " + discountRate + ")";
    }
}
