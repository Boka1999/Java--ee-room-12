package com.digi.helper;

import com.digi.controller.model.User;
import com.digi.exceptions.BadRequestException;
import org.apache.commons.lang3.StringUtils;

// For Name validation
public class UserHelper {
    public static final String NAME_REGEX = "^[A-Z][a-z]+-*$";
    public static final String NAME_REGEX_MSG = "User name can only contain alphanumeric characters ";
    public static final String NAME_NULL_MSG  = "Username can not be null or empty";
// For Surname validation
public static final String SURNAME_REGEX = "^[A-Z][a-z]+-*$";
    public static final String SURNAME_REGEX_MSG = "User surname can only contain alphanumeric characters ";
    public static final String SURNAME_NULL_MSG  = "User surname can not be null or empty";
//  Year validation
    public static final String YEAR_FORMAT_MSG = "Year must be between 1930 and 2020";
// Email validation
    public static final String EMAIL_FORMAT_MSG  = "Email must be a valid email  address ";
    public static final String EMAIL_NULL_MSG  = "Email can not be null or empty ";
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,15}$";
// Password validation
    public static final String PASSWORD_LENGTH_MSG = "Password must be at least 8 characters long";
    public static final String PASSWORD_NULL_MSG  = "Password can not be null or empty";
    public static final String PASSWORD_FORMAT_MSG  = "Password mast contain at least 1 uppercase letter, 1 lowercase letter, 1 digit";

    /**
     * this method for validating user fields
     * @param user - contains fields for validate
     */
    public static void validateFields(User user) {
        if (StringUtils.isBlank(user.getName())) {
            throw new BadRequestException(NAME_NULL_MSG);
        } else if (!user.getName().matches(NAME_REGEX)) {
            throw new BadRequestException(NAME_REGEX_MSG);
        }
        if (StringUtils.isBlank(user.getSurname())) {
            throw new BadRequestException(SURNAME_NULL_MSG);
        } else if (!user.getSurname().matches(SURNAME_REGEX)) {
            throw new BadRequestException(SURNAME_REGEX_MSG);
        }
        //validate year
        validateYear(user.getYear());
        if (StringUtils.isBlank(user.getEmail())) {
            throw new BadRequestException(EMAIL_NULL_MSG);
        } else if (!user.getEmail().matches(EMAIL_REGEX)) {
            throw new BadRequestException(EMAIL_FORMAT_MSG);
        }
        // validate password
        validatePassword(user.getPassword());
    }
    private static void validateYear ( int year){
        if (year < 1930 || year > 2020) {
            throw new BadRequestException(YEAR_FORMAT_MSG);

        }
    }

    public static void validatePassword ( String password){
        if (StringUtils.isBlank(password)) {
            throw new BadRequestException(PASSWORD_NULL_MSG);
        }
        if (password.length() < 8) {
            throw new BadRequestException(PASSWORD_LENGTH_MSG);
        }  int countOfDigits = 0;
        int countOfUppercase = 0;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                countOfDigits++;
            } else if (Character.isUpperCase(password.charAt(i))) {
                countOfUppercase++;
            }
        }
        if ((countOfDigits == 0) || (countOfUppercase == 0)){
            throw new BadRequestException(PASSWORD_FORMAT_MSG);

        }
    }
    }
