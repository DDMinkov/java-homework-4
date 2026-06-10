package org.spacetravel.service;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.spacetravel.entity.Client;
import org.spacetravel.entity.Planet;
import org.spacetravel.entity.Ticket;
import org.spacetravel.util.HibernateUtil;

import java.util.List;

public class TicketCrudService {

    public Ticket create(Long clientId, String fromPlanetId, String toPlanetId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();

            if (clientId == null) throw new IllegalArgumentException("clientId must not be null");
            Client client = s.get(Client.class, clientId);
            if (client == null) throw new IllegalArgumentException("Client not found: " + clientId);

            if (fromPlanetId == null) throw new IllegalArgumentException("fromPlanetId must not be null");
            Planet from = s.get(Planet.class, fromPlanetId);
            if (from == null) throw new IllegalArgumentException("Planet not found: " + fromPlanetId);

            if (toPlanetId == null) throw new IllegalArgumentException("toPlanetId must not be null");
            Planet to = s.get(Planet.class, toPlanetId);
            if (to == null) throw new IllegalArgumentException("Planet not found: " + toPlanetId);

            Ticket ticket = new Ticket(client, from, to);
            s.persist(ticket);
            tx.commit();
            return ticket;
        }
    }

    public Ticket getById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Ticket.class, id);
        }
    }

    public List<Ticket> getAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Ticket", Ticket.class).list();
        }
    }

    public Ticket update(Long id, Long clientId, String fromPlanetId, String toPlanetId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Ticket ticket = s.get(Ticket.class, id);
            if (ticket == null) throw new IllegalArgumentException("Ticket not found: " + id);

            if (clientId != null) {
                Client client = s.get(Client.class, clientId);
                if (client == null) throw new IllegalArgumentException("Client not found: " + clientId);
                ticket.setClient(client);
            }
            if (fromPlanetId != null) {
                Planet from = s.get(Planet.class, fromPlanetId);
                if (from == null) throw new IllegalArgumentException("Planet not found: " + fromPlanetId);
                ticket.setFromPlanet(from);
            }
            if (toPlanetId != null) {
                Planet to = s.get(Planet.class, toPlanetId);
                if (to == null) throw new IllegalArgumentException("Planet not found: " + toPlanetId);
                ticket.setToPlanet(to);
            }
            tx.commit();
            return ticket;
        }
    }

    public void delete(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Ticket ticket = s.get(Ticket.class, id);
            if (ticket != null) s.remove(ticket);
            tx.commit();
        }
    }
}