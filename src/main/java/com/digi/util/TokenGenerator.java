package com.digi.util;

import org.apache.commons.lang3.RandomStringUtils;

public class TokenGenerator {
    public static String generateVerifyCode () {
       return RandomStringUtils.random(6, true, true);
    }
}
