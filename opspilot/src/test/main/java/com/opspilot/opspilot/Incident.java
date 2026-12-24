package com.opspilot.opspilot;

public class Incident {

    private String id;
    private String title;
    private String description;
    private String priority;
    private String status;

    public Incident(String id, String title, String description,
                    String priority, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }
}