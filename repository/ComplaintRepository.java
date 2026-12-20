/*
 * SizaLink — Copyright (c) 2026 Mosa Nkuna. All rights reserved.
 */
package za.sizalink.repository;

import za.sizalink.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findAllByOrderByCreatedAtDesc();
    Optional<Complaint> findByReferenceCodeIgnoreCase(String referenceCode);
    List<Complaint> findByCategoryAndAreaIgnoreCase(String category, String area);
}
