package app.bills;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateBillRequest {
    private String userId;
    private String billName;
    private String vendorName;
    private BillCategory category;
    private LocalDate dueDate;
    private BigDecimal amountDue;
    private BigDecimal amountTotal;
    private String status;     // or BillStatus if you prefer
    private String frequency;  // or BillFrequency
    private String notes;

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getBillName() { return billName; }
    public void setBillName(String billName) { this.billName = billName; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public BillCategory getCategory() { return category; }
    public void setCategory(BillCategory category) { this.category = category; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public BigDecimal getAmountDue() { return amountDue; }
	public void setAmountDue(BigDecimal amountDue) { this.amountDue = amountDue; }
	
	public BigDecimal getAmountTotal() { return amountTotal; }
    public void setAmountTotal(BigDecimal amountTotal) { this.amountTotal = amountTotal; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}

/** 
 * Post request for creating bill
	curl -X POST "http://localhost:9000/bills/create" -H "Content-Type: application/json" -d "{\"userId\":\"U001\",\"billName\":\"Supermarket Bill\",\"vendorName\":\"SP\",\"category\":\"GROCERIES\",\"dueDate\":\"2026-02-15\",\"amountDue\":1200.50,\"amountTotal\":1200.50,\"status\":\"UPCOMING\",\"frequency\":\"MONTHLY\",\"notes\":\"Pay before due date\"}"
	curl -X POST "http://localhost:9000/bills/create" -H "Content-Type: application/json" -d "{\"userId\":\"U001\",\"billName\":\"Student Loans\",\"vendorName\":\"SIT\",\"category\":\"DEBT_PAYMENTS\",\"dueDate\":\"2026-02-15\",\"amountDue\":25000,\"amountTotal\":25000,\"status\":\"PARTIALLY_PAID\",\"frequency\":\"NONE\",\"notes\":\"Pay before due date\"}"
	INSERT Test User
	
INSERT INTO users (
  user_id,
  email,
  password,
  pan_details,
  bank_account,
  ifsc_code,
  banking_partner,
  failed_attempts
) VALUES (
  'U001',                             -- user_id
  'elroy@example.com',                -- email
  'hashed_password_here',             -- password (hash in real apps)
  'ABCDE1234F',                       -- pan_details (example)
  '1234567890',                       -- bank_account
  'DBSS0123456',                      -- ifsc_code (example)
  'DBS',                              -- banking_partner
  0
);
**/