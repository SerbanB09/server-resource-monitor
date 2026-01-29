package org.example;

import java.time.LocalDateTime;

public class Server {
    private String ipAddress;
    private Location location;
    private User owner;
    private String hostname;
    private ServerStatus status;
    private Integer cpuCores;
    private Integer ramGb;
    private Integer storageGb;

    private Server(Builder builder) {
        this.ipAddress = builder.ipAddress;
        this.location = builder.location;
        this.owner = builder.owner;
        this.hostname = builder.hostname;
        this.status = builder.status;
        this.cpuCores = builder.cpuCores;
        this.ramGb = builder.ramGb;
        this.storageGb = builder.storageGb;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getStatus() {
        return status.toString();
    }

    public static class Builder {
        private String ipAddress;
        private Location location;
        private User owner;
        private String hostname;
        private ServerStatus status;
        private Integer cpuCores;
        private Integer ramGb;
        private Integer storageGb;

        public Builder(String ipAddress, Location location, User owner) {
            this.ipAddress = ipAddress;
            this.location = location;
            this.owner = owner;
        }

        public Builder setHostName(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public Builder setStatus(ServerStatus status) {
            this.status = status;
            return this;
        }
        public Builder setCpuCores(Integer cpuCores) {
            this.cpuCores = cpuCores;
            return this;
        }
        public Builder setRamGb(Integer ramGb) {
            this.ramGb = ramGb;
            return this;
        }
        public Builder setStorageGb(Integer storageGb) {
            this.storageGb = storageGb;
            return this;
        }

        public Server build() throws MissingIpAddressException, UserException {
            if (ipAddress == null || ipAddress.equals("")) {
                throw new MissingIpAddressException("MissingIpAddressException: Server IP Address was not provided.");
            }
            if (owner.getName() == null || owner.getName().equals("") || owner.getRole() == null || owner.getRole().equals("")) {
                throw new UserException("UserException: Name and role can't be empty.");
            }
            return new Server(this);
        }
    }
}
