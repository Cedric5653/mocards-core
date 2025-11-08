package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ConditionDTO {
    
    private Integer conditionId;
    
    @NotNull
    private Integer patientId;
    
    private Integer encounterId;
    
    private Integer conditionCodedId;
    
    private String conditionNonCoded;
    
    private String clinicalStatus;
    
    private String verificationStatus;
    
    private LocalDateTime onsetDate;
    
    private LocalDateTime endDate;
    
    private String additionalDetail;
    
    private Boolean voided = false;
    
    private String voidReason;
    
    // Getters and Setters
    public Integer getConditionId() { return conditionId; }
    public void setConditionId(Integer conditionId) { this.conditionId = conditionId; }
    
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    
    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }
    
    public Integer getConditionCodedId() { return conditionCodedId; }
    public void setConditionCodedId(Integer conditionCodedId) { this.conditionCodedId = conditionCodedId; }
    
    public String getConditionNonCoded() { return conditionNonCoded; }
    public void setConditionNonCoded(String conditionNonCoded) { this.conditionNonCoded = conditionNonCoded; }
    
    public String getClinicalStatus() { return clinicalStatus; }
    public void setClinicalStatus(String clinicalStatus) { this.clinicalStatus = clinicalStatus; }
    
    public String getVerificationStatus() { return verificationStatus; }
    public void setVerificationStatus(String verificationStatus) { this.verificationStatus = verificationStatus; }
    
    public LocalDateTime getOnsetDate() { return onsetDate; }
    public void setOnsetDate(LocalDateTime onsetDate) { this.onsetDate = onsetDate; }
    
    public LocalDateTime getEndDate() { return endDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }
    
    public String getAdditionalDetail() { return additionalDetail; }
    public void setAdditionalDetail(String additionalDetail) { this.additionalDetail = additionalDetail; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
}

