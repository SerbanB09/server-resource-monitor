package org.example;

public class Admin extends Operator {
    private int clearanceLevel;

    public Admin(String name, String role, String email, String department, int clearanceLevel) {
        super(name, role, email, department);
        this.clearanceLevel = clearanceLevel;
    }

    @Override
    public void update() {
        Alert alert = this.subject.getLastAlert();
        System.out.println("[ADMIN ALERT] " + super.getName() +
                " ~ SERVER: " + alert.getIpAddress() +
                " | ALERT: " + alert.getMessage() +
                " | SEVERITY: " + alert.getSeverity());
    }
}
