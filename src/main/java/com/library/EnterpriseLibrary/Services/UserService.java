package com.library.EnterpriseLibrary.Services;

import com.library.EnterpriseLibrary.Entities.UserEntity;
import com.library.EnterpriseLibrary.Repositories.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserEntity makeNewUser(UserEntity userEntity){
        return userRepository.save(userEntity);
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }
}
