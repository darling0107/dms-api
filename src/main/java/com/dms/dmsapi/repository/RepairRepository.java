package com.dms.dmsapi.repository;

import com.dms.dmsapi.entity.Repair;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RepairRepository extends JpaRepository<Repair, Long> {
    List<Repair> findByStudentId(Long studentId);

    List<Repair> findByStatus(Repair.Status status);

    List<Repair> findByWorkerId(Long workerId);

    List<Repair> findByWorkerIdAndStatus(Long workerId, Repair.Status status);
}
