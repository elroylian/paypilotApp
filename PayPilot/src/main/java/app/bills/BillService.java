package app.bills;

import java.util.List;

import app.user.User;


public interface BillService {
	
	List<Bill>getBillByUserId(String userId);
	
	
//	void addBill(Bill bill);
	
	public Bill createBill(CreateBillRequest req);
	
	public void deleteBillById(String id);
}
