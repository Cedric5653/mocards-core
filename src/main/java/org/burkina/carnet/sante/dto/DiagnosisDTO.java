package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;

public class DiagnosisDTO {
    
    private Integer diagnosisId;
    
    @NotNull
    private Integer patientId;
    
    private Integer encounterId;
    
    private Integer visitId;
    
    private Integer diagnosisCodedId;
    
    private String diagnosisNonCoded;
    
    private Boolean confirmed = false;
    
    private Boolean primaryDiagnosis = false;
    
    private Integer rank;
    
    private String certainty;
    
    private Boolean voided = false;
    
    private String voidReason;
    
    // Getters and Setters
    public Integer getDiagnosisId() { return diagnosisId; }
    public void setDiagnosisId(Integer diagnosisId) { this.diagnosisId = diagnosisId; }
    
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    
    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }
    
    public Integer getVisitId() { return visitId; }
    public void setVisitId(Integer visitId) { this.visitId = visitId; }
    
    public Integer getDiagnosisCodedId() { return diagnosisCodedId; }
    public void setDiagnosisCodedId(Integer diagnosisCodedId) { this.diagnosisCodedId = diagnosisCodedId; }
    
    public String getDiagnosisNonCoded() { return diagnosisNonCoded; }
    public void setDiagnosisNonCoded(String diagnosisNonCoded) { this.diagnosisNonCoded = diagnosisNonCoded; }
    
    public Boolean getConfirmed() { return confirmed; }
    public void setConfirmed(Boolean confirmed) { this.confirmed = confirmed; }
    
    public Boolean getPrimaryDiagnosis() { return primaryDiagnosis; }
    public void setPrimaryDiagnosis(Boolean primaryDiagnosis) { this.primaryDiagnosis = primaryDiagnosis; }
    
    public Integer getRank() { return rank; }
    public void setRank(Integer rank) { this.rank = rank; }
    
    public String getCertainty() { return certainty; }
    public void setCertainty(String certainty) { this.certainty = certainty; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
}

