package main.java.model;

import main.java.service.PriceCalculator;

import java.math.BigDecimal;

public class ServiceTicket {
    private Car car;
    private Parts part;
    private Staff master;
    private BigDecimal price;
    private boolean isCompleated;
    private CorporateClient corporateClient;

    public Car getCar() {
        return car;
    }
    public BigDecimal getPrice(){
        return price;
    }
    public boolean getIsCompleated(){
        return isCompleated;
    }
    public Parts getPart(){
        return part;
    }
    public Staff getMaster(){
        return master;
    }
    public CorporateClient getCorporateClient() {
        return corporateClient;
    }

    public ServiceTicket(Car car, Staff master, Parts part){
        if (car == null){
            throw new IllegalArgumentException("Не правильно введена машина");
        }
        this.car = car;
        BigDecimal basePrice = PriceCalculator.calculateTotalPrice(part, master);

        this.isCompleated = false;

        if (master == null){
            throw new IllegalArgumentException("Master cant be null");
        }
        this.master = master;
        if (part == null){
            throw new IllegalArgumentException("Part cant be null");
        }
        this.part = part;
         if(master.isBusy()){
             throw new IllegalArgumentException("Master is already busy");
         }
         this.master.setBusy(true);
         this.price = PriceCalculator.calculateTotalPrice(part, master);
    }

    public ServiceTicket(Car car, Staff master, Parts part, CorporateClient corporateClient){
        if (car == null){
            throw new IllegalArgumentException("Не правильно введена машина");
        }
        this.car = car;
        BigDecimal basePrice = PriceCalculator.calculateTotalPrice(part, master);

        this.isCompleated = false;

        if (master == null){
            throw new IllegalArgumentException("Master cant be null");
        }
        this.master = master;
        if (part == null){
            throw new IllegalArgumentException("Part cant be null");
        }
        this.part = part;
        if(master.isBusy()){
            throw new IllegalArgumentException("Master is already busy");
        }
        this.master.setBusy(true);
        this.corporateClient = corporateClient;
        if (corporateClient != null){
            this.price = PriceCalculator.calculateTotalPrice(part, master, corporateClient);
        }
    }
    public void  completeTicket() {
        this.isCompleated = true;
        this.master.setBusy(false);
    }

    @Override
    public String toString(){
        return "Work status: " + car + ", part:" + part + ", Price:" + price + ", " + "Master: " + master + "is compleated: " + isCompleated;
    }
}