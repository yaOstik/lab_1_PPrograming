import com.sun.jdi.ArrayReference;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
public class TransportCompany {
    private String name;
    private List<Car> vehicles;

    public TransportCompany(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cant be clear");
        }
        this.name = name;
        this.vehicles = new ArrayList<>();
    }
    public void addVehicle(Car car){
        if (car == null){
            throw new IllegalArgumentException("Car cant be null");
        }
        this.vehicles.add(car);
    }
    public void sendToService(AutoService service){
        if (service == null){
            throw new IllegalArgumentException("Service cant be null");
        }
        for (Car car : this.vehicles){
            ServiceTicket ticket = new ServiceTicket(car,1000, new Staff("David","Podnebesnyi","3453453", MasterTier.Junior, false), new Parts("Двигун", BigDecimal.valueOf(1000)));
            service.addTicket(ticket);
        }
    }

}
