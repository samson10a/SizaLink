/*
 * SizaLink — Copyright (c) 2026 Mosa Nkuna. All rights reserved.
 */
package za.sizalink.service;

import org.springframework.stereotype.Service;
import za.sizalink.model.Complaint;
import za.sizalink.repository.ComplaintRepository;
import java.util.List;
import java.util.UUID;

@Service
public class ComplaintService {
    private final ComplaintRepository repository;
    private final SizaIntelligenceService intelligence;
    public ComplaintService(ComplaintRepository repository, SizaIntelligenceService intelligence) {
        this.repository = repository; this.intelligence = intelligence;
    }
    public Complaint submit(Complaint c) {
        c.setReferenceCode("SIZA-" + UUID.randomUUID().toString().substring(0,8).toUpperCase());
        c.setPriorityScore(intelligence.calculatePriority(c));
        c.setPriorityLevel(intelligence.priorityLevel(c.getPriorityScore()));
        c.setPossibleDuplicate(repository.findByCategoryAndAreaIgnoreCase(c.getCategory(), c.getArea())
                .stream().anyMatch(old -> old.getDescription().toLowerCase().contains(
                        c.getDescription().toLowerCase().split(" ")[0])));
        return repository.save(c);
    }
    public List<Complaint> all() { return repository.findAllByOrderByCreatedAtDesc(); }
    public Complaint track(String ref) { return repository.findByReferenceCodeIgnoreCase(ref).orElse(null); }
    public long count() { return repository.count(); }
    public long unresolvedCount() {
        return repository.findAll().stream().filter(c -> !"RESOLVED".equals(c.getStatus())).count();
    }
    public int pressureIndex() { return intelligence.communityPressureIndex(all()); }
    public void updateStatus(Long id, String status) {
        Complaint c = repository.findById(id).orElseThrow();
        c.setStatus(status); repository.save(c);
    }
}
