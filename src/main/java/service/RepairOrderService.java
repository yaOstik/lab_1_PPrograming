package main.java.service;

import main.java.model.*;
import main.java.repository.RepairOrderRepository;

import java.util.List;
import java.util.Optional;

public class RepairOrderService {

    private final RepairOrderRepository repairOrderRepository;

    public RepairOrderService(RepairOrderRepository repairOrderRepository) {
        this.repairOrderRepository = repairOrderRepository;
    }

    public ServiceTicket createTicket(Car car, Staff master, Parts... part) {
        ServiceTicket ticket = new ServiceTicket(car, master, part);
        repairOrderRepository.save(ticket);
        return ticket;
    }
    public ServiceTicket createTicket(Car car, Staff master, CorporateClient corporateClient, Parts... part) {
        ServiceTicket ticket = new ServiceTicket(car, master, corporateClient, part);
        repairOrderRepository.save(ticket);
        return ticket;
    }

    public Optional<ServiceTicket> findTicketByVIN(String vinCode) {
        return repairOrderRepository.findByVINcode(vinCode);
    }

    public List<ServiceTicket> getAllTickets() {
        return repairOrderRepository.findAll();
    }
}