package org.example;

import java.util.ArrayList;
import java.util.List;

public class ResourceGroup {
    private List<User> members;
    private String ipAddress;
    private Alert lastAlert;

    public ResourceGroup(String ipAddress) {
        this.members = new ArrayList<>();
        this.ipAddress = ipAddress;
    }

    public void addMember(User user) {
        members.add(user);
    }
    public void removeMember(User user) {
        members.remove(user);
    }
    public List<User> getMembers() {
        return members;
    }
    public String getIpAddress() {
        return ipAddress;
    }
    public Alert getLastAlert() {
        return lastAlert;
    }
    public void setLastAlert(Alert alert) {
        this.lastAlert = alert;
        notifyMembers();
    }
    public void notifyMembers() {
        for (User user : members) {
            user.update();
        }
    }
}
