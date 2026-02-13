package org.example.testevn.dtos;

import org.example.testevn.model.EventStatus;

public class ChangeStatusRequest {

    private EventStatus newStatus;

    public ChangeStatusRequest() {}

    public EventStatus getNewStatus() { return newStatus; }
    public void setNewStatus(EventStatus newStatus) { this.newStatus = newStatus; }
}
