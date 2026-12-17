package edu.service;

import edu.model.Crime;
import edu.model.CrimeType;
import edu.repository.CrimeRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class CrimeService {
    private final CrimeRepository crimeRepository;

    public CrimeService() {
        this.crimeRepository = new CrimeRepository();
    }

    public Crime addCrime(Crime crime) {
        crimeRepository.save(crime);
        return crime;
    }

    public List<Crime> getAllCrimes() {
        return crimeRepository.findAll();
    }

    public Optional<Crime> getCrimeByObjectId(ObjectId id) {
        return crimeRepository.findByObjectId(id);
    }

    public Optional<Crime> getCrimeByAppId(String crimeId) {
        return crimeRepository.findByCrimeId(crimeId);
    }

    public List<Crime> getCrimesByType(CrimeType type) {
        return crimeRepository.findByField("type", type);
    }

    public void updateCrime(Crime crime) {
        crimeRepository.replaceById(crime.getId(), crime);
    }

    public void deleteCrime(ObjectId id) {
        crimeRepository.deleteById(id);
    }

    public void deleteCrimeByAppId(String crimeId) {
        crimeRepository.findByCrimeId(crimeId)
                .ifPresent(crime -> crimeRepository.deleteById(crime.getId()));
    }
}
