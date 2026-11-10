package main.java.demo;

import main.java.model.ServiceTicket;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
public class AutoService {
    private String myAutoService;
    private List<ServiceTicket> tickets;

    public String getMyAutoService(){
        return myAutoService;
    }
    public List<ServiceTicket> getTickets(){
        return tickets;
    }

    public AutoService(String myAutoService){
        if (myAutoService == null || myAutoService.isBlank()) {
            throw new IllegalArgumentException("Некоректно введені дані");
        }
        this.myAutoService = myAutoService;
        this.tickets = new ArrayList<>();
    }
    public void addTicket(ServiceTicket ticket){
        if (ticket == null){
            throw new IllegalArgumentException("Тікет не може бути пустим");
        }
        this.tickets.add(ticket);
    }
    public BigDecimal calculateTotalMoney() {
        BigDecimal total = BigDecimal.valueOf(0);
        for (ServiceTicket ticket : this.tickets) {
            if(ticket.getIsCompleated() == true) {
                total = total.add(ticket.getPrice());
            }
        }
        return total;
    }

}