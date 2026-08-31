package com.emmyscode.library.service;

import com.emmyscode.library.dto.BorrowRequestResponse;
import com.emmyscode.library.entity.Book;
import com.emmyscode.library.entity.BorrowRequest;
import com.emmyscode.library.entity.BorrowStatus;
import com.emmyscode.library.entity.Student;
import com.emmyscode.library.exception.ResourceNotFoundException;
import com.emmyscode.library.repository.BookRepository;
import com.emmyscode.library.repository.BorrowRequestRepository;
import com.emmyscode.library.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;


@Service
public class BorrowService {

    private final BorrowRequestRepository borrowRequestRepository;
    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;

    public BorrowService(BorrowRequestRepository borrowRequestRepository,
                         BookRepository bookRepository,
                         StudentRepository studentRepository) {
        this.borrowRequestRepository = borrowRequestRepository;
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public BorrowRequestResponse requestBorrow(String username, Long bookId) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + username));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));

        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("No copies available for book: " + book.getTitle());
        }

        BorrowRequest request = new BorrowRequest(student, book);
        BorrowRequest saved = borrowRequestRepository.save(request);
        return toResponse(saved);
    }

    @Transactional
    public BorrowRequestResponse approveBorrow(Long requestId) {
        BorrowRequest request = borrowRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow request not found with id: " + requestId));

        if (request.getStatus() != BorrowStatus.PENDING) {
            throw new IllegalStateException("Can only approve PENDING requests. Current status: " + request.getStatus());
        }

        Book book = request.getBook();
        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("No copies available for book: " + book.getTitle());
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        request.setStatus(BorrowStatus.APPROVED);
        request.setApprovalDate(LocalDate.now());
        request.setDueDate(LocalDate.now().plusDays(3));

        BorrowRequest saved = borrowRequestRepository.save(request);
        return toResponse(saved);
    }

    @Transactional
    public BorrowRequestResponse rejectBorrow(Long requestId) {
        BorrowRequest request = borrowRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow request not found with id: " + requestId));

        if (request.getStatus() != BorrowStatus.PENDING) {
            throw new IllegalStateException("Can only reject PENDING requests. Current status: " + request.getStatus());
        }

        request.setStatus(BorrowStatus.REJECTED);
        BorrowRequest saved = borrowRequestRepository.save(request);
        return toResponse(saved);
    }

    @Transactional
    public BorrowRequestResponse returnBook(Long requestId, String username) {
        BorrowRequest request = borrowRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow request not found with id: " + requestId));

        if (!request.getStudent().getUsername().equals(username)) {
            throw new IllegalArgumentException("You can only return your own borrowed books");
        }

        if (request.getStatus() != BorrowStatus.APPROVED) {
            throw new IllegalStateException("Can only return APPROVED borrows. Current status: " + request.getStatus());
        }

        Book book = request.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        request.setStatus(BorrowStatus.RETURNED);
        request.setReturnDate(LocalDate.now());

        BorrowRequest saved = borrowRequestRepository.save(request);
        return toResponse(saved);
    }

    public List<BorrowRequestResponse> getStudentRequests(String username) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + username));

        return borrowRequestRepository.findByStudentId(student.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<BorrowRequestResponse> getPendingRequests() {
        return borrowRequestRepository.findByStatus(BorrowStatus.PENDING)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private BorrowRequestResponse toResponse(BorrowRequest request) {
        return new BorrowRequestResponse(
                request.getId(),
                request.getStudent().getId(),
                request.getStudent().getUsername(),
                request.getBook().getId(),
                request.getBook().getTitle(),
                request.getStatus(),
                request.getRequestDate(),
                request.getApprovalDate(),
                request.getDueDate(),
                request.getReturnDate()
        );
    }
}
