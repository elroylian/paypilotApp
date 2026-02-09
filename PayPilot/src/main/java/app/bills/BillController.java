package app.bills;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.user.User;
import jakarta.websocket.server.PathParam;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/bills")
public class BillController {
	
	
	@Autowired
	BillService bs;
	
	@GetMapping("/all")
	public List<Bill >getBillByUser(@RequestParam String userId) {
		return bs.getBillByUserId(userId);
	}
	
//	@GetMapping("/all/{id}")
//	public List<Bill >getBillByUser(@PathVariable(value = "id") String userId) {
//		return bs.getBillByUserId(userId);
//	}
//	
	
	@PostMapping("/create")
    public ResponseEntity<Bill> create(@RequestBody CreateBillRequest req) {
        return ResponseEntity.ok(bs.createBill(req));
    }
	
	@DeleteMapping("/delete/{id}")
	public void deleteBill(@PathVariable("id") String id) {
		bs.deleteBillById(id);
	}

	
}
