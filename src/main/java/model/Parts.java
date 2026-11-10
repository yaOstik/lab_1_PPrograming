package main.java.model;

import java.math.BigDecimal;
public class Parts {
    private String part;
    private BigDecimal partPrice;

    public String getPart(){
        return part;
    }

    public BigDecimal getPartPrice() {
        return partPrice;
    }
    public Parts(String part, BigDecimal partPrice){
        if (part == null || part.isBlank()){
            throw new IllegalArgumentException("Part name cant be null");
        }
        this.part = part;

        if (partPrice == null || partPrice.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Part price cant be negative");
        }
        this.partPrice = partPrice;
    }
    @Override
    public String toString() {
        return "Деталь: " + part + " Ціна: " + partPrice;
    }

}
