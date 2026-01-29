package com.it.shortlink.service;

import com.it.shortlink.ExceptionHandler.UserNotFoundException;
import com.it.shortlink.entity.User;
import com.it.shortlink.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    public UserServiceImpl() {
    }


    @Override
    public User getById(long id) {

        return userRepo.findById(id).orElseThrow(()->new UserNotFoundException("user not found"));

    }

    @Override
    public User updateUser(User user) {long id = user.getId();

        User existing = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found, id=" + id));

        // update fields (you said you added name)
        existing.setName(user.getName());

        return userRepo.save(existing);
    }

    @Override
    public Integer deleteById(long id) {
        if (!userRepo.existsById(id)) {
            throw new UserNotFoundException("User not found, id=" + id);
        }
        userRepo.deleteById(id);
        return 1;
    }

    @Override
    public User save(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            throw new RuntimeException("name is required");
        }
        return userRepo.save(user);
    }
}
