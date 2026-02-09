package app.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import app.authentication.domain.SignupRequest;


@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserServiceDAO userServiceDAO;

//    @PostMapping("/signup")
//    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
//        userServiceDAO.signup(req);
//        return ResponseEntity.ok("Sign Up Successful");
//    }
}