package main.java.repository;

import main.java.model.ServiceTicket;

import java.util.List;
import java.util.Optional;

public interface RepairOrderRepository {
    void save(ServiceTicket ticket);
    Optional<ServiceTicket> findByVINcode(String VINcode);
    List<ServiceTicket> findAll();
}
