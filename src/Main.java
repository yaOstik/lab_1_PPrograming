import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Parts part1 = new Parts("Колінвал", BigDecimal.valueOf(30000));
        System.out.println(part1);
        Staff master1 = new Staff("Mykola", "Pidgornyi", "09677123", MasterTier.GrandMaster, false);
        Staff master2 = new Staff("Oleg", "Pidgornyi", "09677123", MasterTier.GrandMaster, false);
        System.out.println(master1);

        AutoService service = new AutoService("MalskyGarage");
        Client newClient = new Client("0967177880", "Ostap", "Malskyi");
        System.out.println(newClient);
        Client newClient1 = new Client("1423542423", "Semen","Polskyi");

        for (ServiceTicket ticket : service.getTickets()) {
            System.out.println(ticket);
        }
        Client TransportCompany = new Client("1423542423", "Semen","Polskyi");
        TransportCompany company = new TransportCompany("Lviv Express");
        Buss bus = new Buss("BC1111AA", "Bogdan", "A092", 2015, TransportCompany);
        Taxi taxi = new Taxi("BC2222AA", "Renault", "Logan", 2020, TransportCompany);
        company.addVehicle(bus);
        company.addVehicle(taxi);
        company.sendToService(service);
        System.out.println();

        Car newCar = new Car("BC8888AA", "Nissan", "Skyline r34", 1994, newClient);
        System.out.println(newCar);
        Car newCar1 = new Car("BC7777AA", "Totora", "Mark2", 1999, newClient1);
        System.out.println(newCar1);

        ServiceTicket newTicket = new ServiceTicket(newCar,10000, master1, part1);
        System.out.println(newTicket);
        newTicket.salePrice();
        newTicket.completeTicket();
        System.out.println(newTicket);

        ServiceTicket newTicket1 = new ServiceTicket(newCar1, 1000, master2, part1 );
        System.out.println(newTicket1);
        newTicket1.salePrice();
        System.out.println(newTicket1);

        service.addTicket(newTicket);
        service.addTicket(newTicket1);

        System.out.println("Всього талонів на сервісі: " + service.getTickets().size());

        double totalRevenue = service.calculateTotalMoney();
        System.out.println("Каса сервісу: " + totalRevenue);

    }
}