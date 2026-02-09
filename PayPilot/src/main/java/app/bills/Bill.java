package app.bills;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import app.user.User;



@Entity
@Table(name = "BILL")
public class Bill {

    @Id
    @Column(name = "BILL_ID", length = 50, nullable = false, updatable = false)
    private String billId;

    // If your AppUser entity uses @Table(name="APPUSER") and @Column(name="USERID")
    //(fetch = FetchType.LAZY, optional = false)
    @ManyToOne
    @JoinColumn(name = "USER_ID", referencedColumnName = "user_id", nullable = false)
    private User user;

    @Column(name = "BILL_NAME", length = 100, nullable = false)
    private String billName;

    @Column(name = "VENDOR_NAME", length = 100)
    private String vendorName;

    @Column(name = "CATEGORY", length = 50, nullable = false)
    private BillCategory category;

    @Column(name = "DUE_DATE", nullable = false)
    private LocalDate dueDate;
    
    @Column(name = "AMOUNT_DUE", precision = 10, scale = 2, nullable = false)
    private BigDecimal amountDue;
    
    @Column(name = "AMOUNT_TOTAL", precision = 10, scale = 2, nullable = false)
    private BigDecimal amountTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", length = 20, nullable = false)
    private BillStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "FREQUENCY", length = 20, nullable = false)
    private BillFrequency frequency = BillFrequency.NONE;

    @Column(name = "NOTES", length = 255)
    private String notes;

    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT", nullable = false)
    private LocalDateTime updatedAt;

    // -----------------------------
    // Lifecycle hooks
    // -----------------------------
    @PrePersist
    public void prePersist() {
        if (this.billId == null) {
            this.billId = UUID.randomUUID().toString();
        }
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;

        // Optional: set default status if not provided
        if (this.status == null) {
            this.status = BillStatus.UPCOMING;
        }
        if (this.frequency == null) {
            this.frequency = BillFrequency.NONE;
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // -----------------------------
    // Constructors
    // -----------------------------
    public Bill() {}

    // -----------------------------
    // Getters & Setters
    // -----------------------------
    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getBillName() {
        return billName;
    }

    public void setBillName(String billName) {
        this.billName = billName;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public BillCategory getCategory() {
        return category;
    }

    public void setCategory(BillCategory category) {
        this.category = category;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    

    public BigDecimal getAmountDue() {
		return amountDue;
	}

	public void setAmountDue(BigDecimal amountDue) {
		this.amountDue = amountDue;
	}

	public BigDecimal getAmountTotal() {
        return amountTotal;
    }

    public void setAmountTotal(BigDecimal amountTotal) {
        this.amountTotal = amountTotal;
    }

    public BillStatus getStatus() {
        return status;
    }

    public void setStatus(BillStatus status) {
        this.status = status;
    }

    public BillFrequency getFrequency() {
        return frequency;
    }

    public void setFrequency(BillFrequency frequency) {
        this.frequency = frequency;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}