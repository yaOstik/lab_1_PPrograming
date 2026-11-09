import java.math.BigDecimal;

public class PriceCalculator {
    public static BigDecimal calculateTotalPrice(Parts part, Staff staff){
        if (part == null || staff == null){
            throw new IllegalArgumentException("Parts and stuff cant be null");
        }
        BigDecimal partPrice = part.getPartPrice();
        BigDecimal laborCost = calculateLaborCost(staff.getTier());
        BigDecimal totalPrice = partPrice.add(laborCost);

        if (totalPrice.compareTo(BigDecimal.valueOf(50000)) > 0) {
            totalPrice = totalPrice.multiply(new BigDecimal("0.9"));
        }
        return totalPrice;
    }
    public static BigDecimal calculateTotalPrice(Parts part, Staff staff, CorporateClient corporateClient){
        BigDecimal basePrice = calculateTotalPrice(part, staff);
        if (corporateClient != null){
            return corporateClient.applyDiscount(basePrice);
        } else return basePrice;
    }

    private static BigDecimal calculateLaborCost(MasterTier tier) {
        switch (tier) {
            case Junior:
                return new BigDecimal("5000.00");
            case Middle:
                return new BigDecimal("10000.00");
            case Master:
                return new BigDecimal("15000.00");
            case GrandMaster:
                return new BigDecimal("20000.00");
            default:
                throw new IllegalArgumentException("Your maister tier cant be unknown or null");
        }
    }

}