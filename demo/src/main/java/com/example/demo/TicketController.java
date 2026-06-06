package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Autowired
    private TicketService ser;

    @PostMapping
    public Ticketentity createticket(@RequestBody Ticketentity ticket){
        return ser.createTicket(ticket);
    }

    @GetMapping("/{id}")
    public Ticketentity getTicketById(@PathVariable int id){
        return ser.getticketbyid(id);
    }

    @GetMapping
    public List<Ticketentity> findAllTickets(){
        return ser.findalltickets();
    }

    @PutMapping("/{id}")
    public Ticketentity updateTicket(@PathVariable int id, @RequestBody Ticketentity ticket){
        return ser.updateticket(id,ticket);
    }

    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable int id){
        ser.deleteticket(id);
        return "Ticket deleted successfully";
    }


}
