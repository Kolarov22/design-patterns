package com.campushub.patterns.structural.composite.nodes;

import com.campushub.patterns.structural.composite.AgendaNode;

import java.util.List;
import java.util.stream.Collectors;

public record AgendaGroup(long id, String title, String description, List<AgendaNode> children) implements AgendaNode {
    @Override
    public boolean group() {
        return true;
    }

    @Override
    public int durationMinutes() {
        return children.stream().mapToInt(AgendaNode::durationMinutes).sum();
    }

    @Override
    public int activityCount() {
        return children.stream().mapToInt(AgendaNode::activityCount).sum();
    }

    @Override
    public String describe() {
        String childrenDescribed = children.stream().map(AgendaNode::describe).collect(Collectors.joining(", "));
        return "Group " + title + " description " + description + (childrenDescribed.isEmpty() ? "" : " children (" + childrenDescribed + ")");
    }
}
