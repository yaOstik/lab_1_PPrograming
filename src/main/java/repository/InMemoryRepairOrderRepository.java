package main.java.repository;

import main.java.model.ServiceTicket;

import java.util.*;

public class InMemoryRepairOrderRepository implements RepairOrderRepository {
         private Map<String, ServiceTicket> storage = new HashMap<>();

    @Override
    public void save(ServiceTicket ticket) {
        storage.put(ticket.getCar().getVINcode(), ticket);
    }

    @Override
    public Optional<ServiceTicket> findByVINcode(String VINcode) {
        return Optional.ofNullable(storage.get(VINcode));
    }

    @Override
    public List<ServiceTicket> findAll() {
        return new ArrayList<>(storage.values());
    }
}
