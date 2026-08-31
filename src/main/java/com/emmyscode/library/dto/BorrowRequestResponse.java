package com.emmyscode.library.dto;

import com.emmyscode.library.entity.BorrowStatus;

import java.time.LocalDate;


public class BorrowRequestResponse {

    private Long id;
    private Long studentId;
    private String studentUsername;
    private Long bookId;
    private String bookTitle;
    private BorrowStatus status;
    private LocalDate requestDate;
    private LocalDate approvalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public BorrowRequestResponse() {
    }

    public BorrowRequestResponse(Long id, Long studentId, String studentUsername,
                                  Long bookId, String bookTitle, BorrowStatus status,
                                  LocalDate requestDate, LocalDate approvalDate,
                                  LocalDate dueDate, LocalDate returnDate) {
        this.id = id;
        this.studentId = studentId;
        this.studentUsername = studentUsername;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.status = status;
        this.requestDate = requestDate;
        this.approvalDate = approvalDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentUsername() {
        return studentUsername;
    }

    public void setStudentUsername(String studentUsername) {
        this.studentUsername = studentUsername;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public BorrowStatus getStatus() {
        return status;
    }

    public void setStatus(BorrowStatus status) {
        this.status = status;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public LocalDate getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(LocalDate approvalDate) {
        this.approvalDate = approvalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
