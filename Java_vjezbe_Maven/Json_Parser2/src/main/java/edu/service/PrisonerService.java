package edu.service;

import edu.model.Prisoner;
import edu.repository.PrisonerRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class PrisonerService {
    private final PrisonerRepository prisonerRepository;

    public PrisonerService() {
        this.prisonerRepository = new PrisonerRepository();
    }

    public void addPrisoner(Prisoner prisoner) {
        prisonerRepository.save(prisoner);
    }

    public List<Prisoner> getAllPrisoners() {
        return prisonerRepository.findAll();
    }

    public Optional<Prisoner> getPrisonerByObjectId(ObjectId id) {
        return prisonerRepository.findByObjectId(id);
    }

    public Optional<Prisoner> getPrisonerByAppId(String prisonerId) {
        return prisonerRepository.findByPrisonerId(prisonerId);
    }

    public List<Prisoner> getPrisonersByCriminalRecordId(ObjectId criminalRecordId) {
        return prisonerRepository.findByField("criminalRecordId", criminalRecordId);
    }

    public List<Prisoner> getPrisonersByChargeSheetId(ObjectId chargeSheetId) {
        return prisonerRepository.findByField("chargeSheetId", chargeSheetId);
    }

    public void updatePrisoner(Prisoner prisoner) {
        prisonerRepository.replaceById(prisoner.getId(), prisoner);
    }

    public void deletePrisoner(ObjectId id) {
        prisonerRepository.deleteById(id);
    }

    public void deletePrisonerByAppId(String prisonerId) {
        prisonerRepository.findByPrisonerId(prisonerId)
                .ifPresent(prisoner -> prisonerRepository.deleteById(prisoner.getId()));
    }
}
