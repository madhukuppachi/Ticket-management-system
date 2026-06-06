package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    @Autowired
     private TicketRepo repo;

    public Ticketentity createTicket(Ticketentity ticket){
        return repo.save(ticket);
    }

    public Ticketentity getticketbyid(int id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("Ticket not found"));
    }

    public List<Ticketentity> findalltickets(){
        return repo.findAll();
    }

    public Ticketentity updateticket(int id, Ticketentity updatedticket){
        Ticketentity exticket=repo.findById(id).orElseThrow(()->new RuntimeException("ticket not found"));

        exticket.setTitle(updatedticket.getTitle());
        exticket.setDescription(updatedticket.getDescription());
        exticket.setPriority(updatedticket.getPriority());
        exticket.setStatus(updatedticket.getStatus());
        return repo.save(exticket);

    }

    public void deleteticket(int id){

        Ticketentity exticket=repo.findById(id).orElseThrow(()->new RuntimeException("ticket not found"));
        repo.delete(exticket);

    }

}
