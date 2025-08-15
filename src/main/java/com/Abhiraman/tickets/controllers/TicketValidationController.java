package com.Abhiraman.tickets.controllers;

import com.Abhiraman.tickets.domain.dtos.TicketValidationRequestDto;
import com.Abhiraman.tickets.domain.dtos.TicketValidationResponseDto;
import com.Abhiraman.tickets.domain.entities.TicketValidation;
import com.Abhiraman.tickets.domain.entities.TicketValidationMethod;
import com.Abhiraman.tickets.mappers.TicketValidationMapper;
import com.Abhiraman.tickets.services.TicketValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/ticket-validations")
@RequiredArgsConstructor
public class TicketValidationController {

    private final TicketValidationService ticketValidationService;
    private final TicketValidationMapper ticketValidationMapper;

    @PostMapping
    public ResponseEntity<TicketValidationResponseDto> validateTicket(
            @RequestBody TicketValidationRequestDto ticketValidationRequestDto
            ){
        TicketValidationMethod method = ticketValidationRequestDto.getMethod();
        TicketValidation ticketValidation;
        if(TicketValidationMethod.MANUAL.equals(method)){
            ticketValidation = ticketValidationService.validateTicketManually(ticketValidationRequestDto.getId());
        }else{
            ticketValidation = ticketValidationService.validateTicketByQrCode(
                    ticketValidationRequestDto.getId()
            );
        }
        return ResponseEntity.ok( ticketValidationMapper.toTicketValidationResponseDto(ticketValidation));
    }
}
