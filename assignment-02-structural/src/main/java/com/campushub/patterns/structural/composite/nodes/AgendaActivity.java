package com.campushub.patterns.structural.composite.nodes;

import com.campushub.patterns.structural.composite.AgendaNode;

import java.util.List;

public record AgendaActivity(long id, String title, String description, int durationMinutes) implements AgendaNode {
    public boolean group() { return false; }
    public int activityCount() { return 1; }
    public List<AgendaNode> children() { return List.of(); }
    public String describe() { return "Activity " +  title + " (" + durationMinutes + " minutes)"; }
}
