/*
 * SizaLink — Copyright (c) 2026 Mosa Nkuna. All rights reserved.
 * Siza Intelligence is an experimental project feature; scores are indicative,
 * not official municipal performance ratings or independently validated metrics.
 */
package za.sizalink.service;

import org.springframework.stereotype.Service;
import za.sizalink.model.Complaint;
import java.util.List;

@Service
public class SizaIntelligenceService {
    public int calculatePriority(Complaint c) {
        double severity = clamp(c.getSeverity(), 1, 5) / 5.0 * 100;
        double impact = Math.min(100, Math.max(0, c.getAffectedPeople()));
        double duration = Math.min(100, Math.max(0, c.getDurationDays()) / 30.0 * 100);
        double safety = c.isSafetyRisk() ? 100 : 0;
        return (int)Math.round(severity * .30 + impact * .30 + duration * .20 + safety * .20);
    }

    public String priorityLevel(int score) {
        if (score >= 75) return "CRITICAL";
        if (score >= 50) return "HIGH";
        if (score >= 25) return "MODERATE";
        return "LOW";
    }

    public int communityPressureIndex(List<Complaint> reports) {
        if (reports == null || reports.isEmpty()) return 0;
        double avgPriority = reports.stream().mapToInt(Complaint::getPriorityScore).average().orElse(0);
        long unresolved = reports.stream().filter(c -> !"RESOLVED".equals(c.getStatus())).count();
        double unresolvedRate = unresolved * 100.0 / reports.size();
        double persistence = reports.stream().filter(c -> !"RESOLVED".equals(c.getStatus()))
                .mapToInt(Complaint::getDurationDays).average().orElse(0);
        double persistenceScore = Math.min(100, persistence / 30.0 * 100);
        return (int)Math.round(avgPriority*.60 + unresolvedRate*.25 + persistenceScore*.10
                + Math.min(100, reports.size()*5)*.05);
    }
    private int clamp(int v, int min, int max) { return Math.max(min, Math.min(max, v)); }
}
