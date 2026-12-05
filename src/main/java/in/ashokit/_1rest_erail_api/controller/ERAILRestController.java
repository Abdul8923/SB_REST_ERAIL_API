package in.ashokit._1rest_erail_api.controller;

import in.ashokit._1rest_erail_api.request.Passenger;
import in.ashokit._1rest_erail_api.response.Ticket;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
public class ERAILRestController {
    // Map to ticket values
    Map<Integer,Ticket> tickets = new HashMap<>();
    // POST Request
    @PostMapping(
            value = "/tickets",
            consumes = {"application/xml","application/json"},
            produces ={"application/xml","application/json"}
    )
    public Ticket bookTicket( @RequestBody  Passenger passenger){
        // Randdom id generate
        Random r = new Random();
        int ticketId = r.nextInt();
        // Ticket obj
        Ticket t = new Ticket();
        t.setTicketId(ticketId);
        t.setFrom(passenger.getFrom());
        t.setTo(passenger.getTo());
        t.setTrainNum(passenger.getTrainNum());
        t.setTktcost("1500.0 INR");
        t.setStatus("CONFIRMED");
        // storing values in map
        tickets.put(ticketId,t);
        return t;
    }
    // get request
     //Map containsKey() or get() used
    @GetMapping(
            value = "/tickets/{ticketId}",
            produces = {"application/xml","application/json"}
    )
    public Ticket getTicket( @PathVariable Integer ticketId){
        System.out.println(ticketId);
        if(tickets.containsKey(ticketId)){
            return tickets.get(ticketId);
        }
        return null;
    }

}
