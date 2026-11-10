package main.test;

import main.java.model.*;
import main.java.repository.InMemoryRepairOrderRepository;
import main.java.repository.RepairOrderRepository;
import main.java.service.RepairOrderService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class RepairOrderServiceTest {
    @Test
    void shouldThrowExceptionWhenMasterIsBusy(){
        RepairOrderRepository repository = new InMemoryRepairOrderRepository();
        RepairOrderService service = new RepairOrderService(repository);
        Staff master = new Staff("Sergey", "Zaluznyi", "35424523", MasterTier.Middle, true);
        Parts part = new Parts("Pidviska", BigDecimal.valueOf(60000));
        Client client = new Client("4325235", "Yosyp", "Dranyi");
        Car car = new Car("BC7878AA", "Subaru", "WRX", 1999, client);

        assertThrows(IllegalArgumentException.class, () ->{
            ServiceTicket ticket = service.createTicket(car, master, part);
        });
    }
    @Test
    void shouldSaveTicketToRepository(){
        RepairOrderRepository repository = new InMemoryRepairOrderRepository();
        RepairOrderService service = new RepairOrderService(repository);
        Staff master = new Staff("Sergey", "Zaluznyi", "35424523", MasterTier.Middle, false);
        Parts part = new Parts("Pidviska", BigDecimal.valueOf(60000));
        Client client = new Client("4325235", "Yosyp", "Dranyi");
        Car car = new Car("BC7878AA", "Subaru", "WRX", 1999, client);

        ServiceTicket ticket = service.createTicket(car, master, part);
        assertNotNull(ticket);
        Assertions.assertTrue(repository.findByVINcode("BC7878AA").isPresent());
        System.out.println("Finded car by VIN = " + repository.findByVINcode("BC7878AA"));

    }
}
