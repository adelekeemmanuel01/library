package com.emmyscode.library.controller;

import com.emmyscode.library.dto.BorrowRequestResponse;
import com.emmyscode.library.service.BorrowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;


@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    // Student: request to borrow a book
    @PostMapping("/request")
    public ResponseEntity<BorrowRequestResponse> requestBorrow(@RequestParam Long bookId, Principal principal) {
        BorrowRequestResponse response = borrowService.requestBorrow(principal.getName(), bookId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Admin: approve a borrow request
    @PutMapping("/{id}/approve")
    public ResponseEntity<BorrowRequestResponse> approveBorrow(@PathVariable Long id) {
        return ResponseEntity.ok(borrowService.approveBorrow(id));
    }

    // Admin: reject a borrow request
    @PutMapping("/{id}/reject")
    public ResponseEntity<BorrowRequestResponse> rejectBorrow(@PathVariable Long id) {
        return ResponseEntity.ok(borrowService.rejectBorrow(id));
    }

    // Student: return a borrowed book
    @PutMapping("/{id}/return")
    public ResponseEntity<BorrowRequestResponse> returnBook(@PathVariable Long id,
                                                             Principal principal) {
        return ResponseEntity.ok(borrowService.returnBook(id, principal.getName()));
    }

    // Student: view own borrow history
    @GetMapping("/my-requests")
    public ResponseEntity<List<BorrowRequestResponse>> getMyRequests(Principal principal) {
        return ResponseEntity.ok(borrowService.getStudentRequests(principal.getName()));
    }

    // Admin: view all pending borrow requests
    @GetMapping("/pending")
    public ResponseEntity<List<BorrowRequestResponse>> getPendingRequests() {
        return ResponseEntity.ok(borrowService.getPendingRequests());
    }
}
