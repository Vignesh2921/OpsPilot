package com.opspilot.opspilot;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private static List<Incident> incidents = new ArrayList<>();

    private static int counter = 1;

    @PostMapping
    public Incident createIncident(@RequestBody Incident incident) {

        String id = "INC" + String.format("%03d", counter);

        Incident newIncident = new Incident(
                id,
                incident.getTitle(),
                incident.getDescription(),
                incident.getPriority(),
                "OPEN"
        );

        incidents.add(newIncident);

        counter++;

        return newIncident;
    }

    @GetMapping
    public List<Incident> getIncidents() {

        return incidents;
    }
}