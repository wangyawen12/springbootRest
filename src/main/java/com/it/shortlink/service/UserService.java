package com.it.shortlink.service;

import com.it.shortlink.entity.User;
import org.springframework.stereotype.Service;


public interface UserService {
    User getById(long id);
    User updateUser(User user);
    Integer deleteById(long id);
    User save(User user);
}
