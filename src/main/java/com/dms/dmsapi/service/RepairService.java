package com.dms.dmsapi.service;

import com.dms.dmsapi.entity.Repair;
import com.dms.dmsapi.repository.RepairRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RepairService {

    @Autowired
    private RepairRepository repairRepository;

    public Repair createRepair(Repair repair) {
        return repairRepository.save(repair);
    }

    public List<Repair> getRepairsByStudent(Long studentId) {
        return repairRepository.findByStudentId(studentId);
    }

    public Optional<Repair> getRepairById(Long id) {
        return repairRepository.findById(id);
    }

    public boolean cancelRepair(Long id) {
        Optional<Repair> repairOpt = repairRepository.findById(id);
        if (repairOpt.isPresent()) {
            Repair repair = repairOpt.get();
            if (repair.getStatus() == Repair.Status.PENDING) {
                repair.setStatus(Repair.Status.CANCELLED);
                repairRepository.save(repair);
                return true;
            }
        }
        return false;
    }

    public List<Repair> getPendingRepairs() {
        return repairRepository.findByStatus(Repair.Status.PENDING);
    }

    public boolean dispatchRepair(Long repairId, Long workerId) {
        Optional<Repair> repairOpt = repairRepository.findById(repairId);
        if (repairOpt.isPresent()) {
            Repair repair = repairOpt.get();
            repair.setWorkerId(workerId);
            repair.setStatus(Repair.Status.ASSIGNED);
            repairRepository.save(repair);
            return true;
        }
        return false;
    }

    public int autoDispatch() {
        List<Repair> pendingRepairs = repairRepository.findByStatus(Repair.Status.PENDING);
        int count = 0;
        // Simple strategy: assign to first available worker (mocking worker selection)
        // In real app, we would query workers and load balance.
        // Here we just assign to a dummy worker ID 2 (assuming 2 is a worker) for
        // demonstration
        // or we could leave it as a placeholder.
        // Let's assume we have a method to find a worker.
        Long defaultWorkerId = 2L;

        for (Repair repair : pendingRepairs) {
            repair.setWorkerId(defaultWorkerId);
            repair.setStatus(Repair.Status.ASSIGNED);
            repairRepository.save(repair);
            count++;
        }
        return count;
    }

    public List<Repair> getWorkerTasks(Long workerId) {
        return repairRepository.findByWorkerId(workerId);
    }

    public boolean updateRepairStatus(Long repairId, Repair.Status status) {
        Optional<Repair> repairOpt = repairRepository.findById(repairId);
        if (repairOpt.isPresent()) {
            Repair repair = repairOpt.get();
            repair.setStatus(status);
            repairRepository.save(repair);
            return true;
        }
        return false;
    }

    public boolean completeRepair(Long repairId, String photoUrl) {
        Optional<Repair> repairOpt = repairRepository.findById(repairId);
        if (repairOpt.isPresent()) {
            Repair repair = repairOpt.get();
            repair.setStatus(Repair.Status.DONE);
            // Append photo URL if needed, or just replace/add to description.
            // For simplicity, let's assume images field can store it.
            String currentImages = repair.getImages();
            if (currentImages == null || currentImages.isEmpty()) {
                repair.setImages(photoUrl);
            } else {
                repair.setImages(currentImages + "," + photoUrl);
            }
            repairRepository.save(repair);
            return true;
        }
        return false;
    }
}
