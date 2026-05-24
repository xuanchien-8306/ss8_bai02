package com.bai_02.aspect;

import com.bai_02.entity.Flight;
import com.bai_02.entity.Ticket;
import com.bai_02.repository.FlightRepository;
import com.bai_02.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class BusinessRuleAspect {

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Before("""
        execution(* com.bai_02.service.TicketService.cancelTicket(..))
        && args(ticketId)
    """)
    public void checkCancelRule(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy vé"));

        Flight flight = flightRepository
                .findById(ticket.getFlightId())
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy chuyến bay"));

        long hours = Duration.between(
                LocalDateTime.now(),
                flight.getDepartureTime()
        ).toHours();

        if (hours < 24) {
            throw new RuntimeException(
                    "Không được hủy vé trước giờ bay dưới 24h"
            );
        }
    }
}