/*
 * SizaLink — Copyright (c) 2026 Mosa Nkuna. All rights reserved.
 */
package za.sizalink.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Complaint {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true) private String referenceCode;
    @Column(nullable=false) private String reporterName;
    private String email;
    @Column(nullable=false) private String category;
    @Column(nullable=false) private String area;
    @Column(nullable=false, length=2000) private String description;
    private int severity;
    private int affectedPeople;
    private int durationDays;
    private boolean safetyRisk;
    private int priorityScore;
    private String priorityLevel;
    private String status = "RECEIVED";
    private boolean possibleDuplicate;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId(){return id;}
    public String getReferenceCode(){return referenceCode;}
    public void setReferenceCode(String v){referenceCode=v;}
    public String getReporterName(){return reporterName;}
    public void setReporterName(String v){reporterName=v;}
    public String getEmail(){return email;}
    public void setEmail(String v){email=v;}
    public String getCategory(){return category;}
    public void setCategory(String v){category=v;}
    public String getArea(){return area;}
    public void setArea(String v){area=v;}
    public String getDescription(){return description;}
    public void setDescription(String v){description=v;}
    public int getSeverity(){return severity;}
    public void setSeverity(int v){severity=v;}
    public int getAffectedPeople(){return affectedPeople;}
    public void setAffectedPeople(int v){affectedPeople=v;}
    public int getDurationDays(){return durationDays;}
    public void setDurationDays(int v){durationDays=v;}
    public boolean isSafetyRisk(){return safetyRisk;}
    public void setSafetyRisk(boolean v){safetyRisk=v;}
    public int getPriorityScore(){return priorityScore;}
    public void setPriorityScore(int v){priorityScore=v;}
    public String getPriorityLevel(){return priorityLevel;}
    public void setPriorityLevel(String v){priorityLevel=v;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
    public boolean isPossibleDuplicate(){return possibleDuplicate;}
    public void setPossibleDuplicate(boolean v){possibleDuplicate=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
