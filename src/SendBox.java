public class SendBox    {
    public static int calculateTotal(int sumRemont) {
        System.out.println("Дарова");
        int sumPodatok = sumRemont * 20/100;
        return sumPodatok;
    }

    public static void main(String[] args) {
        int podatok = calculateTotal(5000);
        System.out.println("Податок:" + podatok);

        // Вправа 1: змінні та if / else if / else
        String mark = "Toyota";
        String model = "Corolla";
        int year = 2010;
        double price = 2100.1;
        boolean hasWarranty = true;

        if (year < 2010) {
            System.out.println("Старе авто");
        } else if (year <= 2018) {
            System.out.println("Середнє авто");
        } else {
            System.out.println("Нове авто");
        }

        System.out.println(mark + " " + model + ", " + year + " р.");
        System.out.println("Вартість ремонту: " + price);
        System.out.println("На гарантії: " + hasWarranty);
        System.out.println(0.1 + 0.2);

        // Вправа 2: числа від 1 до 10
        for (int i = 1; i <= 10; i++) {
            System.out.println("Вправа 2");
            System.out.println(i);
        }

        // Вправа 3а: парні числа з if і %
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println("Вправа 3а");
                System.out.println(i);
            }
        }

        // Вправа 3б: парні числа без if, кроком 2
        for (int i = 2; i <= 20; i += 2) {
            System.out.println("Вправа 3б");
            System.out.println(i);
        }

        // Вправа 4: while з балансом (твоя версія з відкатом)
        double balance = 1000;
        while (balance > 0) {
            balance -= 300;
        }
        if (balance < 0) {
            balance += 300;
        }
        System.out.println("Вправа 4");
        System.out.println(balance);
    }

}