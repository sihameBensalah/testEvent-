package org.example.testevn.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Log {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;

    @ManyToOne(optional = false)
    private User actor;

    @ManyToOne(optional = false)
    private Event event;

    @Column(nullable = false, updatable = false)
    private Instant timestamp;

    public Log() {}

    @PrePersist
    public void prePersist() {
        if (timestamp == null) timestamp = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public User getActor() { return actor; }
    public void setActor(User actor) { this.actor = actor; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
