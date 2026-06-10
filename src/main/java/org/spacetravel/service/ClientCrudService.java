package org.spacetravel.service;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.spacetravel.entity.Client;
import org.spacetravel.util.HibernateUtil;

import java.util.List;

public class ClientCrudService {

    public Client create(String name) {
        if (name == null || name.length() < 3 || name.length() > 200)
            throw new IllegalArgumentException("Name must be 3–200 chars");
        Client client = new Client(name);
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(client);
            tx.commit();
        }
        return client;
    }

    public Client getById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Client.class, id);
        }
    }

    public List<Client> getAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Client", Client.class).list();
        }
    }

    public Client update(Long id, String newName) {
        if (newName == null || newName.length() < 3 || newName.length() > 200)
            throw new IllegalArgumentException("Name must be 3–200 chars");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Client client = s.get(Client.class, id);
            if (client == null) throw new IllegalArgumentException("Client not found: " + id);
            client.setName(newName);
            tx.commit();
            return client;
        }
    }

    public void delete(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Client client = s.get(Client.class, id);
            if (client != null) s.remove(client);
            tx.commit();
        }
    }
}