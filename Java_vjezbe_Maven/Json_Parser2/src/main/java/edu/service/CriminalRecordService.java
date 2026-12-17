package edu.service;

import edu.model.CriminalRecord;
import edu.repository.CriminalRecordRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class CriminalRecordService {
    private final CriminalRecordRepository criminalRecordRepository;

    public CriminalRecordService() {
        this.criminalRecordRepository = new CriminalRecordRepository();
    }

    public CriminalRecord addRecord(CriminalRecord record) {
        criminalRecordRepository.save(record);
        return record;
    }

    public List<CriminalRecord> getAllRecords() {
        return criminalRecordRepository.findAll();
    }

    public Optional<CriminalRecord> findRecordByAppId(String recordId) {
        return criminalRecordRepository.findByRecordId(recordId);
    }

    public Optional<CriminalRecord> findRecordByObjectId(ObjectId id) {
        return criminalRecordRepository.findByObjectId(id);
    }

    public void updateRecord(CriminalRecord record) {
        criminalRecordRepository.replaceById(record.getId(), record);
    }

    public void deleteRecord(ObjectId id) {
        criminalRecordRepository.deleteById(id);
    }

    public void deleteRecordByAppId(String recordId) {
        criminalRecordRepository.findByRecordId(recordId)
                .ifPresent(record -> criminalRecordRepository.deleteById(record.getId()));
    }
}
