package com.attendance.system.factory;

import com.attendance.system.model.Administrator;
import com.attendance.system.model.Faculty;
import com.attendance.system.model.Role;
import com.attendance.system.model.Student;
import com.attendance.system.model.*;

public class UserFactory {

    public static User createUser(Role role) {
        if (role == null) {
            throw new IllegalArgumentException("Role must not be null");
        }

        return switch (role) {
            case STUDENT -> new Student();
            case FACULTY -> new Faculty();
            case ADMIN -> new Administrator();
        };
    }
}