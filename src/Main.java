public class Main {
    public static void main(String[] args) {
        Client newClient = new Client("0967177880", "Ostap", "Malskyi");
        System.out.println(newClient);
        Client newClient1 = new Client("1423542423", "Semen","Polskyi");
        System.out.println(newClient1);

        Car newCar = new Car("BC8888AA", "Nissan", "Skyline r34", 1994, newClient);
        System.out.println(newCar);
        Car newCar1 = new Car("BC7777AA", "Totora", "Mark2", 1999, newClient1);
        System.out.println(newCar1);

        ServiceTicket newTicket = new ServiceTicket(newCar, "Відавал циліндра", 150000);
        System.out.println(newTicket);
        newTicket.salePrice();
        newTicket.completeTicket();
        System.out.println(newTicket);

        ServiceTicket newTicket1 = new ServiceTicket(newCar1, "Заниження підвіскт", 100000);
        System.out.println(newTicket1);
        newTicket1.salePrice();
        System.out.println(newTicket1);

    }
}