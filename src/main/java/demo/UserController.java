package demo;


import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> findAll() {
        return userService.findAll();
    }
    @PostMapping
    public User create(@RequestBody User user) {
    		return userService.create(user);
    }
    @DeleteMapping(path = "{id}")
    public void deleteUser(@PathVariable Integer id) {
    		userService.delete(id);
    }
    
    @PutMapping(path = "{id}")
    public void update(@PathVariable Integer id,
    		   @RequestParam(required = false) String name,
    		   @RequestParam(required = false) String email,
    		   @RequestParam(required = false) Integer age
    		) {
    	  userService.update(id,name,email,age);
    }
    
    

}
