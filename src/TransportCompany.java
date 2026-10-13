import com.sun.jdi.ArrayReference;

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
            ServiceTicket ticket = new ServiceTicket(car, "Плановий техогляд", 10000.0);
            service.addTicket(ticket);
        }
    }

}
