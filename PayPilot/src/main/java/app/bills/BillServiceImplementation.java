package app.bills;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.user.User;
import app.user.UserDAO;
import jakarta.transaction.Transactional;

@Service
public class BillServiceImplementation implements BillService{

	@Autowired
	private BillRepository br;
	
	@Autowired
	private UserDAO ud;
	

	public BillServiceImplementation(BillRepository billRepository, UserDAO userRepository) {
        this.br = billRepository;
        this.ud = userRepository;
    }
	
	
	/** 
	 * Create Bill
	 * **/
	@Transactional
    public Bill createBill(CreateBillRequest req) {

        // ✅ Must load managed User entity
        User user = ud.findById(req.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found: " + req.getUserId()));

        Bill bill = new Bill();
        bill.setUser(user); // ✅ THIS fixes your “Bill.user is null/transient” error

        bill.setBillName(req.getBillName());
        bill.setVendorName(req.getVendorName());
        bill.setCategory(req.getCategory());
        bill.setDueDate(req.getDueDate());
        bill.setAmountDue(req.getAmountDue());
        bill.setAmountTotal(req.getAmountTotal());
        bill.setNotes(req.getNotes());

        // If you’re using enums in Bill entity:
        bill.setStatus(req.getStatus() == null ? BillStatus.UPCOMING : BillStatus.valueOf(req.getStatus()));
        bill.setFrequency(req.getFrequency() == null ? BillFrequency.NONE : BillFrequency.valueOf(req.getFrequency()));

        return br.save(bill);
    }


	@Override
	public List<Bill> getBillByUserId(String id) {
		// TODO Auto-generated method stub
		return br.findByUser_UserId(id);
	}


	@Override
	@Transactional
	public void deleteBillById(String id) {
		// TODO Auto-generated method stub
		br.deleteById(id);
	}

//	@Override
//	@Transactional
//	public void addBill(Bill bill) {
//		// TODO Auto-generated method stub
//		br.save(bill);
//	}
	
	


}
