package com.Abhiraman.tickets.services;

import com.Abhiraman.tickets.domain.entities.QrCode;
import com.Abhiraman.tickets.domain.entities.Ticket;

import java.util.UUID;

public interface QrCodeService {

    QrCode generateQrCode(Ticket ticket);

    byte[] getQrCodeImageForUserAndTicket(UUID userId, UUID ticketId);
}
