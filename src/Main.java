import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Parts part1 = new Parts("Колінвал", BigDecimal.valueOf(30000));
        System.out.println(part1);
        Staff master1 = new Staff("Mykola", "Pidgornyi", "09677123", MasterTier.GrandMaster, false);
        Staff master2 = new Staff("Oleg", "Pidgornyi", "09677123", MasterTier.Junior, false);
        Staff master3 = new Staff("Mykola", "Prostofilya", "423556", MasterTier.Master, false);
        System.out.println(master1);

        AutoService service = new AutoService("MalskyGarage");
        Client newClient1 = new Client("0967177880", "Ostap", "Malskyi");
        System.out.println(newClient1);
        Client newClient2 = new Client("1423542423", "Semen","Polskyi");
        System.out.println(newClient2);
        CorporateClient newCorporateClient1 = new CorporateClient("SpaceX","41234253", BigDecimal.valueOf(0.7));
        System.out.println(newCorporateClient1);

        for (ServiceTicket ticket : service.getTickets()) {
            System.out.println(ticket);
        }

        Car newCar1 = new Car("BC8888AA", "Nissan", "Skyline r34", 1994, newClient1);
        System.out.println(newCar1);
        Car newCar2 = new Car("BC7777AA", "Totora", "Mark2", 1999, newClient2);
        System.out.println(newCar2);
        Car newCorpCar1 = new Car("AA345BB", "Woltswagen", "TT", 2015, newCorporateClient1);
        System.out.println(newCorpCar1);

        ServiceTicket newTicket1 = new ServiceTicket(newCar1, master1, part1);
        System.out.println(newTicket1);
        newTicket1.completeTicket();
        System.out.println(newTicket1);

        ServiceTicket newTicket2 = new ServiceTicket(newCar2, master2, part1);
        System.out.println(newTicket2);
        newTicket2.completeTicket();
        System.out.println(newTicket2);

        ServiceTicket newTicket3 = new ServiceTicket(newCorpCar1, master3, part1);
        System.out.println(newTicket3);
        newTicket3.completeTicket();
        System.out.println(newTicket3);

        service.addTicket(newTicket1);
        service.addTicket(newTicket2);
        service.addTicket(newTicket3);

        System.out.println("Всього талонів на сервісі: " + service.getTickets().size());
        System.out.println("Загальна виручка: " + service.calculateTotalMoney());

    }
}