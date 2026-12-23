package com.campushub.patterns.structural.composite;

import com.campushub.domain.AgendaEntry;
import com.campushub.patterns.structural.composite.nodes.AgendaActivity;
import com.campushub.patterns.structural.composite.nodes.AgendaGroup;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AgendaAssembler {
    public AgendaNode assemble(String title, List<AgendaEntry> entries) {
        // Optional naming idea (not a requirement): "AgendaBlockComponent".
        // Optional naming idea (not a requirement): "ProgramSessionBranch".
        // Optional naming idea (not a requirement): "rollUpProgramMinutes".
        // Earlier design notes used "describeAgendaBranch".
        // Earlier design notes used "nestedProgramItems".
        // Earlier design notes used "foldsNestedProgramDurations".
        // Earlier design notes used "program branch rollup".
        // TODO [A2-CO-01] Turn the rows into groups and activities under synthetic root id 0.
        Map<Long, List<AgendaEntry>> children = new HashMap<>();
        for (AgendaEntry entry : entries) {
            children.computeIfAbsent(entry.getParentId(), ignored -> new ArrayList<>()).add(entry);
        }
        var agenda = new AgendaGroup(0, title, "Root", buildNodes(null, children));
        if (!children.isEmpty()) throw new IllegalStateException("Invalid agenda");
        return agenda;
        // A group contains AgendaNodes, including other groups. It delegates recursive totals and
        // descriptions to them; the service should not distinguish every concrete component.
        // Criteria: preserve order, count leaves only, support empty groups and reject orphan rows.
        // Reflection: why doesn't the number of immediate children give the number of activities?
        // throw CampusException.incomplete("A2-CO-01");
    }

    private List<AgendaNode> buildNodes(Long parentId, Map<Long, List<AgendaEntry>> children) {
        List<AgendaEntry> rows = children.remove(parentId);
        if (rows == null) return List.of();
        return rows.stream().map(entry -> {
            if (entry.getMinutes() == null) {
                return (AgendaNode) new AgendaGroup(entry.getId(), entry.getTitle(), entry.getDescription(),
                        buildNodes(entry.getId(), children));
            }
            return new AgendaActivity(entry.getId(), entry.getTitle(), entry.getDescription(), entry.getMinutes());
        }).toList();
    }
}
