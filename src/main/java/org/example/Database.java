package org.example;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class Database {
    private static Database instance = null;

    private Set<Server> servers;
    private Set<ResourceGroup> resourceGroups;
    private Set<Alert> alerts;

    private Database() {
        this.servers = new HashSet<Server>();
        this.resourceGroups = new HashSet<>();
        this.alerts = new HashSet<>();
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void addServer(Server server) {
        servers.add(server);
    }
    public void addAlert(Alert alert) {
        alerts.add(alert);
    }
    public void addResourceGroup(ResourceGroup resourceGroup) {
        resourceGroups.add(resourceGroup);
    }
    public void addServers(Collection<Server> servers) {
        if (servers != null) {
            this.servers.addAll(servers);
        }
    }
    public void addResourceGroups(Collection<ResourceGroup> resourceGroups) {
        if (resourceGroups != null) {
            this.resourceGroups.addAll(resourceGroups);
        }
    }
}
