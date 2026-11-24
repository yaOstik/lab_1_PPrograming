package main.java.demo;

import main.java.model.*;
import main.java.repository.InMemoryRepairOrderRepository;
import main.java.repository.RepairOrderRepository;
import main.java.service.RepairOrderService;

import java.math.BigDecimal;

public class CarServiceDemo {
    public static void main(String[] args){
        RepairOrderRepository repository1 = new InMemoryRepairOrderRepository();

        RepairOrderService service1 = new RepairOrderService(repository1);

        AutoService service = new AutoService("MalskyGarage");

        Staff master1 = new Staff("Mykola", "Pidgornyi", "09677123", MasterTier.GrandMaster, false);
        Staff master2 = new Staff("Oleg", "Pidgornyi", "09677123", MasterTier.Junior, false);
        Staff master3 = new Staff("Mykola", "Prostofilya", "423556", MasterTier.Master, false);

        Parts part1 = new Parts("Колінвал", BigDecimal.valueOf(100000));
        Parts part2 = new Parts("Повне ТО", BigDecimal.valueOf(30000));

        Client newClient1 = new Client("0967177880", "Ostap", "Malskyi");
        Client newClient2 = new Client("1423542423", "Semen","Polskyi");

        CorporateClient newCorporateClient1 = new CorporateClient("SpaceX","41234253", BigDecimal.valueOf(0.9));

        Car newCar1 = new Car("BC8888AA", "Nissan", "Skyline r34", 1994, newClient1);
        Car newCar2 = new Car("BC7777AA", "Totora", "Mark2", 1999, newClient2);
        Car newCorpCar1 = new Car("AA345BB", "Woltswagen", "TT", 2015, newCorporateClient1);

        ServiceTicket t1 = service1.createTicket(newCar1, master1, part1);
        ServiceTicket t2 = service1.createTicket(newCar2, master2, part2);
        ServiceTicket t3 = service1.createTicket(newCorpCar1, master3, newCorporateClient1, part1);

        t3.addPart(part2);

        t1.completeTicket();
        t3.completeTicket();

        System.out.println("\n=== Talon history ===");
        for (ServiceTicket ticket : service1.getAllTickets()) {
            System.out.println(ticket);
        }

        System.out.println("\n----------------------------------------");

        System.out.println("Total talons amount: " + service1.getAllTickets().size());

        BigDecimal totalRevenue = service1.getAllTickets().stream()
                .map(ServiceTicket::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Total money: " + totalRevenue);

        System.out.println("Neggative result");
        try {
            service1.createTicket(newCar1, master2, part1);

        } catch (IllegalArgumentException e) {
            System.out.println("Catch illegal error: " + e.getMessage());
        }

    }
}
