package com.dms.dmsapi.repository;

import com.dms.dmsapi.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByRepairId(Long repairId);
}
