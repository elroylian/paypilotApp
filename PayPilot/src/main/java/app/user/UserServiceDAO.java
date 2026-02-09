package app.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//import app.authentication.domain.SignupRequest;
//import app.user.domain.User;
//import app.user.domain.UserStatus;

@Service
public class UserServiceDAO {

    @Autowired
    private UserDAO userDAO;

//    public void signup(SignupRequest req) {
//        if (userDAO.existsById(req.getUserId())) {
//            throw new RuntimeException("Account already exist");
//        }
//
//        User user = new User();
//        user.setUserId(req.getUserId());
//        user.setEmail(req.getEmail());
//        user.setPassword(req.getPassword());
//        user.setPanDetails(req.getPanDetails());
//        user.setBankAccountNumber(req.getBankAccountNumber());
//        user.setIfscCode(req.getIfscCode());
//        user.setBankingPartner(req.getBankingPartner());
//        user.setStatus(UserStatus.PENDING);
//
//        userDAO.save(user);
//    }
}