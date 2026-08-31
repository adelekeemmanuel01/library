package com.emmyscode.library.repository;

import com.emmyscode.library.entity.BorrowRequest;
import com.emmyscode.library.entity.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface BorrowRequestRepository extends JpaRepository<BorrowRequest, Long> {

    List<BorrowRequest> findByStudentId(Long studentId);

    List<BorrowRequest> findByStatus(BorrowStatus status);
}
