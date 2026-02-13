package org.example.testevn.controller;

import org.example.testevn.model.Log;
import org.example.testevn.service.LogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @GetMapping("/events/{eventId}")
    public ResponseEntity<List<Log>> logsByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(logService.getEventLogs(eventId));
    }
}
