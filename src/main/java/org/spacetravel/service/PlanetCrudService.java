package org.spacetravel.service;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.spacetravel.entity.Planet;
import org.spacetravel.util.HibernateUtil;

import java.util.List;

public class PlanetCrudService {

    public Planet create(String id, String name) {
        if (id == null || !id.matches("[A-Z0-9]+"))
            throw new IllegalArgumentException("Planet id must be uppercase letters/digits only");
        if (name == null || name.isEmpty() || name.length() > 500)
            throw new IllegalArgumentException("Name must be 1–500 chars");
        Planet planet = new Planet(id, name);
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(planet);
            tx.commit();
        }
        return planet;
    }

    public Planet getById(String id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Planet.class, id);
        }
    }

    public List<Planet> getAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Planet", Planet.class).list();
        }
    }

    public Planet update(String id, String newName) {
        if (newName == null || newName.isEmpty() || newName.length() > 500)
            throw new IllegalArgumentException("Name must be 1–500 chars");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Planet planet = s.get(Planet.class, id);
            if (planet == null) throw new IllegalArgumentException("Planet not found: " + id);
            planet.setName(newName);
            tx.commit();
            return planet;
        }
    }

    public void delete(String id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Planet planet = s.get(Planet.class, id);
            if (planet != null) s.remove(planet);
            tx.commit();
        }
    }
}