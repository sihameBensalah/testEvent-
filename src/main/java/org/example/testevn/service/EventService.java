package org.example.testevn.service;

import org.example.testevn.Repository.EventRepository;
import org.example.testevn.Repository.UserRepository;
import org.example.testevn.dtos.*;
import org.example.testevn.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;
    private final LogService logService;

    public EventService(EventRepository eventRepository,
                        UserRepository userRepository,
                        CurrentUserService currentUserService,   // ✅ même type
                        LogService logService) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.currentUserService = currentUserService;
        this.logService = logService;
    }

    // ---------- Mapper ----------
    public EventResponse toResponse(Event e) {
        EventResponse r = new EventResponse();
        r.setId(e.getId());
        r.setTitle(e.getTitle());
        r.setDescription(e.getDescription());
        r.setEventDate(e.getEventDate());
        r.setStatus(e.getStatus() != null ? e.getStatus().name() : null);
        r.setCreatedAt(e.getCreatedAt());

        r.setCreatedBy(e.getCreatedBy() != null ? e.getCreatedBy().getEmail() : null);
        r.setAssignedTo(e.getAssignedTo() != null ? e.getAssignedTo().getEmail() : null);

        return r;
    }

    // ---------- Read ----------
    public List<EventResponse> all() {
        return eventRepository.findAll().stream().map(this::toResponse).toList();
    }

    public EventResponse get(Long id) {
        Event e = eventRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));
        return toResponse(e);
    }

    // ---------- Create ----------
    @Transactional
    public EventResponse create(CreateEventRequest req) {
        User creator = currentUserService.requireCurrentUser();

        User assigned = null;
        if (req.getAssignedToUserId() != null) {
            assigned = userRepository.findById(req.getAssignedToUserId())
                    .orElseThrow(() -> new IllegalArgumentException("Assigned user not found"));
        }

        Event event = new Event();
        event.setTitle(req.getTitle());
        event.setDescription(req.getDescription());
        event.setEventDate(req.getEventDate());
        event.setStatus(EventStatus.DRAFT);
        event.setCreatedBy(creator);
        event.setAssignedTo(assigned);

        Event saved = eventRepository.save(event);
        return toResponse(saved);
    }

    // ---------- Update ----------
    @Transactional
    public EventResponse update(Long eventId, UpdateEventRequest req) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        if (event.getStatus() == EventStatus.CLOSED) {
            throw new IllegalStateException("Cannot modify a CLOSED event");
        }

        User assigned = null;
        if (req.getAssignedToUserId() != null) {
            assigned = userRepository.findById(req.getAssignedToUserId())
                    .orElseThrow(() -> new IllegalArgumentException("Assigned user not found"));
        }

        if (req.getTitle() != null) event.setTitle(req.getTitle());
        if (req.getDescription() != null) event.setDescription(req.getDescription());
        if (req.getEventDate() != null) event.setEventDate(req.getEventDate());

        if (req.getAssignedToUserId() != null) {
            event.setAssignedTo(assigned);
        }

        Event saved = eventRepository.save(event);
        return toResponse(saved);
    }

    // ---------- Status workflow ----------
    @Transactional
    public EventResponse changeStatus(Long eventId, ChangeStatusRequest req) {
        User actor = currentUserService.requireCurrentUser();

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        EventStatus oldStatus = event.getStatus();
        EventStatus newStatus = req.getNewStatus();

        if (oldStatus == EventStatus.CLOSED) {
            throw new IllegalStateException("CLOSED event cannot change status");
        }
        if (oldStatus == newStatus) {
            return toResponse(event);
        }

        boolean allowed = switch (oldStatus) {
            case DRAFT ->
                    (newStatus == EventStatus.SUBMITTED) && (actor.getRole() == Role.MANAGER);
            case SUBMITTED ->
                    (actor.getRole() == Role.ADMIN) &&
                            (newStatus == EventStatus.APPROVED || newStatus == EventStatus.REJECTED);
            case APPROVED, REJECTED ->
                    (newStatus == EventStatus.CLOSED) && (actor.getRole() == Role.ADMIN);
            case CLOSED -> false;
        };

        if (!allowed) {
            throw new IllegalStateException(
                    "Forbidden transition: " + oldStatus + " -> " + newStatus + " for role " + actor.getRole()
            );
        }

        event.setStatus(newStatus);
        Event saved = eventRepository.save(event);

        logService.record(saved, oldStatus, newStatus, actor);

        return toResponse(saved);
    }
}
