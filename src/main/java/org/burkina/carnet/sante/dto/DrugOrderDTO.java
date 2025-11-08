package org.burkina.carnet.sante.dto;

public class DrugOrderDTO {
    private Integer orderId;
    private Integer drugId;
    private Double dose;
    private Boolean asNeeded;
    private String dosingType;
    private String dosingInstructions;
    private Integer duration;
    private Double quantity;
    private Boolean dispenseAsWritten;
    private Integer numRefills;
    private Integer creator;

    // Constructors
    public DrugOrderDTO() {}

    // Getters and Setters
    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public Integer getDrugId() { return drugId; }
    public void setDrugId(Integer drugId) { this.drugId = drugId; }

    public Double getDose() { return dose; }
    public void setDose(Double dose) { this.dose = dose; }

    public Boolean getAsNeeded() { return asNeeded; }
    public void setAsNeeded(Boolean asNeeded) { this.asNeeded = asNeeded; }

    public String getDosingType() { return dosingType; }
    public void setDosingType(String dosingType) { this.dosingType = dosingType; }

    public String getDosingInstructions() { return dosingInstructions; }
    public void setDosingInstructions(String dosingInstructions) { this.dosingInstructions = dosingInstructions; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }

    public Boolean getDispenseAsWritten() { return dispenseAsWritten; }
    public void setDispenseAsWritten(Boolean dispenseAsWritten) { this.dispenseAsWritten = dispenseAsWritten; }

    public Integer getNumRefills() { return numRefills; }
    public void setNumRefills(Integer numRefills) { this.numRefills = numRefills; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}

