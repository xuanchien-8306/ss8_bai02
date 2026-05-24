package com.bai_02.service;

import com.bai_02.entity.Flight;
import com.bai_02.entity.Ticket;
import com.bai_02.repository.FlightRepository;
import com.bai_02.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    // args(flightNumber, passengerName)
    public String bookTicket(String flightNumber,
                             String passengerName) {

        Flight flight = flightRepository
                .findByFlightNumber(flightNumber)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy chuyến bay"));

        int updated = flightRepository
                .decreaseSeat(flightNumber);

        if (updated == 0) {
            throw new RuntimeException("Hết vé");
        }

        Ticket ticket = Ticket.builder()
                .flightId(flight.getId())
                .passengerName(passengerName)
                .status("BOOKED")
                .build();

        ticketRepository.save(ticket);

        return "Đặt vé thành công";
    }

    // args(ticketId)
    public String cancelTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy vé"));

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);

        return "Hủy vé thành công";
    }
}