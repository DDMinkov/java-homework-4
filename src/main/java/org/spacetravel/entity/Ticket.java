package org.spacetravel.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "from_planet_id", nullable = false)
    private Planet fromPlanet;

    @ManyToOne
    @JoinColumn(name = "to_planet_id", nullable = false)
    private Planet toPlanet;

    public Ticket() {}

    public Ticket(Client client, Planet fromPlanet, Planet toPlanet) {
        this.client = client;
        this.fromPlanet = fromPlanet;
        this.toPlanet = toPlanet;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Planet getFromPlanet() { return fromPlanet; }
    public void setFromPlanet(Planet fromPlanet) { this.fromPlanet = fromPlanet; }
    public Planet getToPlanet() { return toPlanet; }
    public void setToPlanet(Planet toPlanet) { this.toPlanet = toPlanet; }

    @Override
    public String toString() {
        return "Ticket{id=" + id + ", client=" + client + ", from=" + fromPlanet + ", to=" + toPlanet + "}";
    }
}