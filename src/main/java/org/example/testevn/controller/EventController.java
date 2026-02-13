package org.example.testevn.controller;

import org.example.testevn.dtos.*;
import org.example.testevn.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> all() {
        return ResponseEntity.ok(eventService.all());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.get(id));
    }

    @PostMapping
    public ResponseEntity<EventResponse> create(@RequestBody CreateEventRequest req) {
        return ResponseEntity.ok(eventService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventResponse> update(@PathVariable Long id, @RequestBody UpdateEventRequest req) {
        return ResponseEntity.ok(eventService.update(id, req));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<EventResponse> changeStatus(@PathVariable Long id, @RequestBody ChangeStatusRequest req) {
        return ResponseEntity.ok(eventService.changeStatus(id, req));
    }
}
