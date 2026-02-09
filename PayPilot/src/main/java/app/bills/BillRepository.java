package app.bills;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import app.user.User;

@Repository
public interface BillRepository extends CrudRepository<Bill, String>{
	

	// Pass the AppUser entity
    List<Bill> findByUser(User user);

    // Pass the userId directly (nested property traversal)
    List<Bill> findByUser_UserId(String userId);

    // Common: filter by category for a user
    List<Bill> findByUser_UserIdAndCategory(String userId, String category);

    // Common: due date range
    List<Bill> findByUser_UserIdAndDueDateBetween(String userId, LocalDate from, LocalDate to);

    // Common: status
    List<Bill> findByUser_UserIdAndStatus(String userId, BillStatus status);

    // Search by bill name (contains, ignore case)
    List<Bill> findByUser_UserIdAndBillNameContainingIgnoreCase(String userId, String search);

}
