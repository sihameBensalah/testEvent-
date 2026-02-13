package org.example.testevn.dtos;

import java.time.LocalDateTime;

public class UpdateEventRequest {

    private String title;
    private String description;
    private LocalDateTime eventDate;

    public UpdateEventRequest() {}
    private Long assignedToUserId;

    public Long getAssignedToUserId() { return assignedToUserId; }
    public void setAssignedToUserId(Long assignedToUserId) { this.assignedToUserId = assignedToUserId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getEventDate() { return eventDate; }
    public void setEventDate(LocalDateTime eventDate) { this.eventDate = eventDate; }
}
