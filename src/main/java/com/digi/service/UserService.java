package com.digi.service;

import com.digi.controller.model.User;
import com.digi.exceptions.BadRequestException;
import com.digi.helper.UserHelper;
import com.digi.repository.UserRepository;
import com.digi.repository.imp.UserRepositoryJdbc;
import com.digi.util.TokenGenerator;

public class UserService {
    public void save(User user) {
        // validate user fields
        UserRepository repository = new UserRepositoryJdbc();
        String verifyCode = TokenGenerator.generateVerifyCode();
        UserHelper.validateFields(user);
        user.setVerifyCode(verifyCode);
        User existingUser = repository.getUserByEmail(user.getEmail());
        if (existingUser != null) {
            throw new BadRequestException("User With Given Email Already Exists");
        }
        repository.save(user);

    }
}
