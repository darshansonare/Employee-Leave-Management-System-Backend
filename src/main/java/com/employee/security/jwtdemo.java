package com.employee.security;

import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.SignatureAlgorithm;

public class jwtdemo {
    public static void main(String[] args) {
        var key = Keys.secretKeyFor(SignatureAlgorithm.HS256); // 256-bit key
        String base64Key = Encoders.BASE64.encode(key.getEncoded());
        System.out.println("Your secure JWT key: " + base64Key);
    }
}

