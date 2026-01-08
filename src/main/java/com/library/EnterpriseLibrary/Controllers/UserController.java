package com.library.EnterpriseLibrary.Controllers;

import com.library.EnterpriseLibrary.Entities.UserEntity;
import com.library.EnterpriseLibrary.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/new")
    public UserEntity makeNewUser(@RequestBody UserEntity userEntity){
        return userService.makeNewUser(userEntity);
    }

    @GetMapping("/all")
    public List<UserEntity> getAllUsers(){
        return userService.getAllUsers();
    }
}
