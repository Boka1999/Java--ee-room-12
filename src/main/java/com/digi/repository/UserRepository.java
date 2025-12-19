package com.digi.repository;

import com.digi.controller.model.User;

public interface UserRepository {
    void save(User user);
    User getUserByEmail (String email);

}
