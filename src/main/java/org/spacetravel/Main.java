package org.spacetravel;

import org.spacetravel.entity.Client;
import org.spacetravel.entity.Planet;
import org.spacetravel.entity.Ticket;
import org.spacetravel.service.ClientCrudService;
import org.spacetravel.service.PlanetCrudService;
import org.spacetravel.service.TicketCrudService;

public class Main {
    public static void main(String[] args) {
        ClientCrudService clientService = new ClientCrudService();
        PlanetCrudService planetService = new PlanetCrudService();
        TicketCrudService ticketService = new TicketCrudService();

        // --- Client CRUD ---
        Client c = clientService.create("Zara");
        System.out.println("Created: " + c);
        System.out.println("All clients: " + clientService.getAll());
        clientService.update(c.getId(), "Zara Updated");
        System.out.println("Updated: " + clientService.getById(c.getId()));
        clientService.delete(c.getId());
        System.out.println("Deleted client, now: " + clientService.getById(c.getId()));

        // --- Planet CRUD ---
        Planet p = planetService.create("NEP", "Neptune");
        System.out.println("Created: " + p);
        planetService.update("NEP", "Neptune Prime");
        System.out.println("Updated: " + planetService.getById("NEP"));
        planetService.delete("NEP");

        // --- Ticket CRUD ---
        Ticket t = ticketService.create(1L, "EARTH", "MARS");
        System.out.println("Created ticket: " + t);
        System.out.println("All tickets count: " + ticketService.getAll().size());
        ticketService.delete(t.getId());

        // --- Validation checks ---
        System.out.println("\n-- Validation tests --");
        try { ticketService.create(null, "EARTH", "MARS"); }
        catch (Exception e) { System.out.println("Expected error: " + e.getMessage()); }

        try { ticketService.create(1L, "FAKEID", "MARS"); }
        catch (Exception e) { System.out.println("Expected error: " + e.getMessage()); }

        try { ticketService.create(1L, "EARTH", null); }
        catch (Exception e) { System.out.println("Expected error: " + e.getMessage()); }

        System.out.println("All done.");
    }
}