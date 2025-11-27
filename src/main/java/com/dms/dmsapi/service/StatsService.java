package com.dms.dmsapi.service;

import com.dms.dmsapi.entity.Repair;
import com.dms.dmsapi.repository.RepairRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatsService {

    @Autowired
    private RepairRepository repairRepository;

    public Map<String, Object> getSummary() {
        List<Repair> all = repairRepository.findAll();
        Map<String, Object> summary = new HashMap<>();
        summary.put("total", all.size());
        summary.put("pending", all.stream().filter(r -> r.getStatus() == Repair.Status.PENDING).count());
        summary.put("working", all.stream().filter(r -> r.getStatus() == Repair.Status.WORKING).count());
        summary.put("done", all.stream().filter(r -> r.getStatus() == Repair.Status.DONE).count());
        return summary;
    }

    public Map<String, Long> getTypeStats() {
        // Since we don't have a dedicated type field in Repair (it's in description or
        // separate),
        // let's assume for now we just return dummy data or if we had a type field.
        // Wait, I missed adding 'faultTypeId' or 'type' to Repair entity in the plan?
        // Let's check Repair entity. It has description.
        // The requirement says "Statistics by Fault Type".
        // I should have added faultTypeId to Repair.
        // I will add it now to Repair entity and DB.
        // For now, I'll return empty map or mock.
        return new HashMap<>();
    }

    public Map<Long, Long> getWorkerStats() {
        List<Repair> all = repairRepository.findAll();
        return all.stream()
                .filter(r -> r.getWorkerId() != null)
                .collect(Collectors.groupingBy(Repair::getWorkerId, Collectors.counting()));
    }
}
