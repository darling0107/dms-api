package com.dms.dmsapi.service;

import com.dms.dmsapi.entity.Comment;
import com.dms.dmsapi.entity.Repair;
import com.dms.dmsapi.repository.CommentRepository;
import com.dms.dmsapi.repository.RepairRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private RepairRepository repairRepository;

    public boolean verifyRepair(Long repairId, boolean isQualified) {
        Optional<Repair> repairOpt = repairRepository.findById(repairId);
        if (repairOpt.isPresent()) {
            Repair repair = repairOpt.get();
            if (isQualified) {
                repair.setStatus(Repair.Status.VERIFIED);
            } else {
                // If not qualified, maybe reopen? Or just mark as ASSIGNED again?
                // Requirement says "Initiate secondary repair".
                // Let's set back to PENDING or ASSIGNED. Let's say PENDING to be safe.
                repair.setStatus(Repair.Status.PENDING);
            }
            repairRepository.save(repair);
            return true;
        }
        return false;
    }

    public Comment addComment(Comment comment) {
        return commentRepository.save(comment);
    }
}
