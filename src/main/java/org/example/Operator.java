package org.example;

public class Operator extends User {
    private String department;

    public Operator(String name, String role, String email, String department) {
        super(name, role, email);
        this.department = department;
    }

    @Override
    public void update() {
        Alert alert = this.subject.getLastAlert();
        System.out.println("[OPERATOR INFO] " + super.getName() +
                " ~ Department: " + department +
                " | Message: " + alert.getMessage());
    }
}