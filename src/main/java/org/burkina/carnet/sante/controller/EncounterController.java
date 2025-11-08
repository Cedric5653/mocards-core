package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.EncounterDTO;
import org.burkina.carnet.sante.dto.ObsDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.service.EncounterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/encounters")
public class EncounterController {
    
    @Autowired
    private EncounterService encounterService;
    
    @PostMapping
    public ResponseEntity<EncounterDTO> createEncounter(@RequestBody EncounterDTO encounterDTO) {
        Encounter encounter = convertToEntity(encounterDTO);
        List<Obs> obsList = null;
        if (encounterDTO.getObs() != null) {
            obsList = encounterDTO.getObs().stream()
                    .map(this::convertObsDTOToEntity)
                    .collect(Collectors.toList());
        }
        Encounter savedEncounter = encounterService.createEncounterWithObs(encounter, obsList);
        EncounterDTO responseDTO = convertToDetailedDTO(savedEncounter);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EncounterDTO> getEncounterById(@PathVariable Integer id) {
        Optional<Encounter> encounterOpt = encounterService.findById(id);
        if (encounterOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        EncounterDTO encounterDTO = convertToDetailedDTO(encounterOpt.get());
        return ResponseEntity.ok(encounterDTO);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<EncounterDTO>> getPatientEncounters(@PathVariable Integer patientId) {
        List<Encounter> encounters = encounterService.findByPatientId(patientId);
        List<EncounterDTO> encounterDTOs = encounters.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(encounterDTOs);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<EncounterDTO> updateEncounter(@PathVariable Integer id, @RequestBody EncounterDTO encounterDTO) {
        Optional<Encounter> existingEncounterOpt = encounterService.findById(id);
        if (existingEncounterOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Encounter existingEncounter = existingEncounterOpt.get();
        updateEncounterFromDTO(existingEncounter, encounterDTO);
        Encounter updatedEncounter = encounterService.save(existingEncounter);
        EncounterDTO responseDTO = convertToDTO(updatedEncounter);
        return ResponseEntity.ok(responseDTO);
    }
    
    @DeleteMapping("/{id}/void")
    public ResponseEntity<EncounterDTO> voidEncounter(@PathVariable Integer id, @RequestParam String reason) {
        try {
            Encounter voidedEncounter = encounterService.voidEncounter(id, reason);
            EncounterDTO encounterDTO = convertToDTO(voidedEncounter);
            return ResponseEntity.ok(encounterDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/{id}/unvoid")
    public ResponseEntity<EncounterDTO> unvoidEncounter(@PathVariable Integer id) {
        try {
            Encounter encounter = encounterService.unvoidEncounter(id);
            EncounterDTO encounterDTO = convertToDTO(encounter);
            return ResponseEntity.ok(encounterDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/{id}/obs")
    public ResponseEntity<ObsDTO> addObsToEncounter(@PathVariable Integer id, @RequestBody ObsDTO obsDTO) {
        Optional<Encounter> encounterOpt = encounterService.findById(id);
        if (encounterOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Obs obs = convertObsDTOToEntity(obsDTO);
        obs.setEncounter(encounterOpt.get());
        obs.setPerson(encounterOpt.get().getPatient().getPerson());
        Obs savedObs = encounterService.updateObs(obs);
        ObsDTO responseDTO = convertObsToDTO(savedObs);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    
    @PutMapping("/obs/{obsId}")
    public ResponseEntity<ObsDTO> updateObs(@PathVariable Integer obsId, @RequestBody ObsDTO obsDTO) {
        Optional<Obs> existingObsOpt = encounterService.findObsById(obsId);
        if (existingObsOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Obs existingObs = existingObsOpt.get();
        updateObsFromDTO(existingObs, obsDTO);
        Obs updatedObs = encounterService.updateObs(existingObs);
        ObsDTO responseDTO = convertObsToDTO(updatedObs);
        return ResponseEntity.ok(responseDTO);
    }
    
    @DeleteMapping("/obs/{obsId}/void")
    public ResponseEntity<ObsDTO> voidObs(@PathVariable Integer obsId, @RequestParam String reason) {
        try {
            Obs voidedObs = encounterService.voidObs(obsId, reason);
            ObsDTO obsDTO = convertObsToDTO(voidedObs);
            return ResponseEntity.ok(obsDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    private EncounterDTO convertToDTO(Encounter encounter) {
        EncounterDTO dto = new EncounterDTO();
        dto.setEncounterId(encounter.getEncounterId());
        dto.setEncounterDatetime(encounter.getEncounterDatetime());
        dto.setVoided(encounter.getVoided());
        dto.setVoidReason(encounter.getVoidReason());
        dto.setUuid(encounter.getUuid());
        dto.setCreator(encounter.getCreator());
        dto.setDateCreated(encounter.getDateCreated());
        dto.setChangedBy(encounter.getChangedBy());
        dto.setDateChanged(encounter.getDateChanged());
        dto.setVoidedBy(encounter.getVoidedBy());
        dto.setDateVoided(encounter.getDateVoided());
        if (encounter.getPatient() != null) {
            dto.setPatientId(encounter.getPatient().getPatientId());
            dto.setPatientName(encounter.getPatient().getPatientId().toString());
        }
        if (encounter.getEncounterType() != null) {
            dto.setEncounterTypeId(encounter.getEncounterType().getEncounterTypeId());
            dto.setEncounterTypeName(encounter.getEncounterType().getName());
        }
        if (encounter.getLocation() != null) {
            dto.setLocationId(encounter.getLocation().getLocationId());
            dto.setLocationName(encounter.getLocation().getName());
        }
        dto.setFormId(encounter.getFormId());
        return dto;
    }
    
    private EncounterDTO convertToDetailedDTO(Encounter encounter) {
        EncounterDTO dto = convertToDTO(encounter);
        List<Obs> obsList = encounterService.getEncounterObs(encounter.getEncounterId());
        List<ObsDTO> obsDTOs = obsList.stream()
                .filter(obs -> obs.getObsGroup() == null)
                .map(this::convertObsToDTO)
                .collect(Collectors.toList());
        dto.setObs(obsDTOs);
        return dto;
    }
    
    private ObsDTO convertObsToDTO(Obs obs) {
        ObsDTO dto = new ObsDTO();
        dto.setObsId(obs.getObsId());
        dto.setObsDatetime(obs.getObsDatetime());
        dto.setComment(obs.getComment());
        dto.setVoided(obs.getVoided());
        dto.setVoidReason(obs.getVoidReason());
        dto.setUuid(obs.getUuid());
        dto.setCreator(obs.getCreator());
        dto.setDateCreated(obs.getDateCreated());
        dto.setVoidedBy(obs.getVoidedBy());
        dto.setDateVoided(obs.getDateVoided());
        if (obs.getPerson() != null) {
            dto.setPersonId(obs.getPerson().getPersonId());
            dto.setPersonName(obs.getPerson().getPersonId().toString());
        }
        if (obs.getConcept() != null) {
            dto.setConceptId(obs.getConcept().getConceptId());
            dto.setConceptName(obs.getConcept().getConceptId().toString());
        }
        if (obs.getEncounter() != null) {
            dto.setEncounterId(obs.getEncounter().getEncounterId());
        }
        dto.setValueText(obs.getValueText());
        dto.setValueNumeric(obs.getValueNumeric());
        dto.setValueDatetime(obs.getValueDatetime());
        dto.setValueBoolean(obs.getValueBoolean());
        if (obs.getValueCoded() != null) {
            dto.setValueCodedId(obs.getValueCoded().getConceptId());
            dto.setValueCodedName(obs.getValueCoded().getConceptId().toString());
        }
        if (obs.getObsGroup() != null) {
            dto.setObsGroupId(obs.getObsGroup().getObsId());
        }
        if (obs.getGroupMembers() != null && !obs.getGroupMembers().isEmpty()) {
            List<ObsDTO> memberDTOs = obs.getGroupMembers().stream()
                    .map(this::convertObsToDTO)
                    .collect(Collectors.toList());
            dto.setGroupMembers(memberDTOs);
        }
        return dto;
    }
    
    private Encounter convertToEntity(EncounterDTO dto) {
        Encounter encounter = new Encounter();
        encounter.setEncounterDatetime(dto.getEncounterDatetime() != null ? dto.getEncounterDatetime() : LocalDateTime.now());
        encounter.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        encounter.setFormId(dto.getFormId());
        return encounter;
    }
    
    private Obs convertObsDTOToEntity(ObsDTO dto) {
        Obs obs = new Obs();
        obs.setObsDatetime(dto.getObsDatetime() != null ? dto.getObsDatetime() : LocalDateTime.now());
        obs.setComment(dto.getComment());
        obs.setCreator(dto.getCreator() != null ? dto.getCreator() : 1);
        obs.setValueText(dto.getValueText());
        obs.setValueNumeric(dto.getValueNumeric());
        obs.setValueDatetime(dto.getValueDatetime());
        obs.setValueBoolean(dto.getValueBoolean());
        return obs;
    }
    
    private void updateEncounterFromDTO(Encounter encounter, EncounterDTO dto) {
        if (dto.getEncounterDatetime() != null) {
            encounter.setEncounterDatetime(dto.getEncounterDatetime());
        }
        encounter.setChangedBy(1);
    }
    
    private void updateObsFromDTO(Obs obs, ObsDTO dto) {
        if (dto.getValueText() != null) {
            obs.setValueText(dto.getValueText());
        }
        if (dto.getValueNumeric() != null) {
            obs.setValueNumeric(dto.getValueNumeric());
        }
        if (dto.getValueDatetime() != null) {
            obs.setValueDatetime(dto.getValueDatetime());
        }
        if (dto.getValueBoolean() != null) {
            obs.setValueBoolean(dto.getValueBoolean());
        }
        if (dto.getComment() != null) {
            obs.setComment(dto.getComment());
        }
    }
}
