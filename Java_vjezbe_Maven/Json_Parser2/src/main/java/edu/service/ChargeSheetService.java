package edu.service;

import edu.model.ChargeSheet;
import edu.repository.ChargeSheetRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ChargeSheetService {
    private final ChargeSheetRepository chargeSheetRepository;

    public ChargeSheetService() {
        this.chargeSheetRepository = new ChargeSheetRepository();
    }

    public void addChargeSheet(ChargeSheet chargeSheet) {
        chargeSheetRepository.save(chargeSheet);
    }

    public List<ChargeSheet> getAllChargeSheets() {
        return chargeSheetRepository.findAll();
    }

    public Optional<ChargeSheet> getChargeSheetByObjectId(ObjectId id) {
        return chargeSheetRepository.findByObjectId(id);
    }

    public Optional<ChargeSheet> getChargeSheetByCaseNumber(String caseNumber) {
        return chargeSheetRepository.findByCaseNumber(caseNumber);
    }

    public List<ChargeSheet> getChargeSheetsByCriminalRecordId(ObjectId criminalRecordId) {
        return chargeSheetRepository.findByField("criminalRecordId", criminalRecordId);
    }

    public void updateChargeSheet(ChargeSheet chargeSheet) {
        chargeSheetRepository.replaceById(chargeSheet.getId(), chargeSheet);
    }

    public void deleteChargeSheet(ObjectId id) {
        chargeSheetRepository.deleteById(id);
    }

    public void deleteChargeSheetByCaseNumber(String caseNumber) {
        chargeSheetRepository.findByCaseNumber(caseNumber)
                .ifPresent(chargeSheet -> chargeSheetRepository.deleteById(chargeSheet.getId()));
    }
}
