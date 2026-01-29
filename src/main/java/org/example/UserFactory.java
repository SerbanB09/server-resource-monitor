package org.example;

public class UserFactory {
    public static User createUser(String name, String role, String email, String department, String clearance) throws UserException {
        if (name == null || name.isEmpty() ||  role == null || role.isEmpty()) {
            throw new UserException("UserException: Name and role can't be empty.");
        }
        if (role.equalsIgnoreCase("admin")) {
            return new Admin(name, role, email, department, Integer.parseInt(clearance));
        } else {
            return new Operator(name, role, email, department);
        }
    }
}
