package edu.service;

import edu.model.Complaint;
import edu.repository.ComplaintRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ComplaintService {
    private final ComplaintRepository complaintRepository;

    public ComplaintService() {
        this.complaintRepository = new ComplaintRepository();
    }

    public void addComplaint(Complaint complaint) {
        complaintRepository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> getComplaintById(ObjectId id) {
        return complaintRepository.findByObjectId(id);
    }

    public List<Complaint> getComplaintsByReporter(String reporter) {
        return complaintRepository.findByField("reportedBy", reporter);
    }

    public void updateComplaint(Complaint complaint) {
        complaintRepository.replaceById(complaint.getId(), complaint);
    }

    public void deleteComplaint(ObjectId id) {
        complaintRepository.deleteById(id);
    }
}
