package org.example.testevn.service;

import org.example.testevn.Repository.LogRepository;
import org.example.testevn.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogService {

    private final LogRepository logRepository;

    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public void record(Event event, EventStatus oldStatus, EventStatus newStatus, User changedBy) {

        String action = "STATUS_CHANGE: " + oldStatus + " -> " + newStatus;

        Log log = new Log();
        log.setAction(action);
        log.setActor(changedBy);

        log.setEvent(event);

        logRepository.save(log);
    }

    public List<Log> getEventLogs(Long eventId) {
        return logRepository.findByEventIdOrderByTimestampAsc(eventId);
    }
}
