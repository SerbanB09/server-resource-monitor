package org.example;

public class User {
    private String name;
    private String role;
    private String email;
    protected ResourceGroup subject;

    public User(String name, String role, String email) {
        this.name = name;
        this.role = role;
        this.email = email;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setSubject(ResourceGroup subject) {
        this.subject = subject;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return name.equals(user.getName()) && role.equals(user.getRole());
    }

    public void update() {
        System.out.println("User " + name + " (" + role + ") received the alert: " + subject.getLastAlert().getMessage());
    }
}
