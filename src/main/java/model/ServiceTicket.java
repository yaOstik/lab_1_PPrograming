package main.java.model;

import main.java.service.PriceCalculator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ServiceTicket {
    private Car car;
    private List<Parts> part;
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
    public List<Parts> getPart(){
        return part;
    }
    public Staff getMaster(){
        return master;
    }
    public CorporateClient getCorporateClient() {
        return corporateClient;
    }

    public ServiceTicket(Car car, Staff master, Parts... part){
        if (car == null){
            throw new IllegalArgumentException("Не правильно введена машина");
        }
        this.car = car;

        this.isCompleated = false;

        if (master == null){
            throw new IllegalArgumentException("Master cant be null");
        }
        this.master = master;
        if (part == null){
            throw new IllegalArgumentException("Part cant be null");
        }
        for(Parts p: part) {
            if (p == null) {
                throw new IllegalArgumentException("Part cant be null");
            }
        }
        this.part = new ArrayList<>(List.of(part));
         if(master.isBusy()){
             throw new IllegalArgumentException("Master is already busy");
         }
         this.master.setBusy(true);
         this.price = PriceCalculator.calculateTotalPrice(this.part, master);
    }

    public ServiceTicket(Car car, Staff master, CorporateClient corporateClient, Parts... part){
        if (car == null){
            throw new IllegalArgumentException("Не правильно введена машина");
        }
        this.car = car;

        this.isCompleated = false;

        if (master == null){
            throw new IllegalArgumentException("Master cant be null");
        }
        this.master = master;
        if (part == null){
            throw new IllegalArgumentException("Part cant be null");
        }
        for(Parts p: part) {
            if (p == null) {
                throw new IllegalArgumentException("Part cant be null");
            }
        }
        this.part = new ArrayList<>(List.of(part));
        if(master.isBusy()){
            throw new IllegalArgumentException("Master is already busy");
        }
        this.master.setBusy(true);
        this.corporateClient = corporateClient;
            this.price = PriceCalculator.calculateTotalPrice(this.part, master, corporateClient);
    }
    public void  completeTicket() {
        this.isCompleated = true;
        this.master.setBusy(false);
    }
    public void addPart(Parts... newPart) {
        if (newPart == null) {
            throw new IllegalArgumentException("Parts cannot be null");
        }
        for (Parts p : newPart) {
            if (p == null) {
                throw new IllegalArgumentException("Part item cannot be null");
            }
        }
        this.part.addAll(Arrays.asList(newPart));
        this.price = PriceCalculator.calculateTotalPrice(this.part, this.master, this.corporateClient);
    }

    @Override
    public String toString(){
        return "Work status: " + car + ", part:" + part + ", Price:" + price + ", " + "Master: " + master + "is compleated: " + isCompleated;
    }
}