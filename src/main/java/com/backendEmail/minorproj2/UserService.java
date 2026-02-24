package com.backendEmail.minorproj2;

public interface UserService {

        void register(SignUpRequest request);
        String verifyToken(String token);
}
