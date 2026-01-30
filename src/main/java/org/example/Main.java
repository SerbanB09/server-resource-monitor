package org.example;

import javax.xml.crypto.Data;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        String pathType = args[0];

        if (pathType.equalsIgnoreCase("servers")) {
            loadServers(args[1]);
        } else if (pathType.equalsIgnoreCase("groups")) {
            loadGroups(args[1]);
        } else if (pathType.equalsIgnoreCase("listener")) {
            loadServers(args[1]);
            loadGroups(args[2]);
            loadListeners(args[3]);
        }
    }

    public static void loadServers(String filePath) {
        String inputPath = filePath + ".in";
        String outputPath = filePath + ".out";

        try (BufferedReader br = new BufferedReader(new FileReader(inputPath));
             PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            String line = br.readLine();
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split("\\|", -1);

                if (parts[0].equals("ADD SERVER")) {
                    try {
                        User owner = UserFactory.createUser(parts[9], parts[10], parts[11], parts[12], parts[13]);

                        Location location = new Location.Builder(parts[4]).
                                setCity(parts[5]).
                                setAddress(parts[6]).
                                build();
                        Server.Builder serverBuilder = new Server.Builder(parts[2], location, owner).
                                setHostName(parts[1]).
                                setStatus(ServerStatus.valueOf(parts[3]));
                        if (!parts[14].isEmpty()) {
                            serverBuilder.setCpuCores(Integer.parseInt(parts[14]));
                        }
                        if (!parts[15].isEmpty()) {
                            serverBuilder.setRamGb(Integer.parseInt(parts[15]));
                        }
                        if (!parts[16].isEmpty()) {
                            serverBuilder.setStorageGb(Integer.parseInt(parts[16]));
                        }

                        Server server = serverBuilder.build();

                        Database.getInstance().addServer(server);
                        writer.println("ADD SERVER: " + server.getIpAddress() + ": " + server.getStatus());
                    } catch (LocationException | UserException | MissingIpAddressException e) {
                        writer.println("ADD SERVER: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadGroups(String filePath) {
        String inputPath = filePath + ".in";
        String outputPath = filePath + ".out";

        try (BufferedReader br = new BufferedReader(new FileReader(inputPath));
             PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            String line = br.readLine();
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split("\\|", -1);

                if (parts[0].equals("ADD GROUP")) {
                    try {
                        String ip = parts[1];

                        if (ip == null || ip.isEmpty()) {
                            throw new MissingIpAddressException("MissingIpAddressException: Server IP Address was not provided.");
                        }

                        ResourceGroup resourceGroup = new ResourceGroup(ip);
                        Database.getInstance().addResourceGroup(resourceGroup);

                        writer.println("ADD GROUP: " + ip);
                    } catch (MissingIpAddressException e) {
                        writer.println("ADD GROUP: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                } else if (parts[0].equals("FIND GROUP")) {
                    try {
                        String ip = parts[1];

                        if (ip == null || ip.isEmpty()) {
                            throw new MissingIpAddressException("MissingIpAddressException: Server IP Address was not provided.");
                        }

                        ResourceGroup resourceGroup = Database.getInstance().findResourceGroupByIpAddress(ip);
                        if (resourceGroup == null) {
                            writer.println("FIND GROUP: Group not found: ipAddress = " + ip);
                        } else {
                            writer.println("FIND GROUP: " + ip);
                        }
                    } catch (MissingIpAddressException e) {
                        writer.println("FIND GROUP: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                } else if (parts[0].equals("REMOVE GROUP")) {
                    try {
                        String ip = parts[1];

                        if (ip == null || ip.isEmpty()) {
                            throw new MissingIpAddressException("MissingIpAddressException: Server IP Address was not provided.");
                        }

                        if (Database.getInstance().removeResourceGroupByIpAddress(ip)) {
                            writer.println("REMOVE GROUP: " + ip);
                        } else {
                            writer.println("REMOVE GROUP: Group not found: ipAddress = " + ip);
                        }
                    } catch (MissingIpAddressException e) {
                        writer.println("REMOVE GROUP: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                } else if (parts[0].equals("ADD MEMBER")) {
                    try {
                        String ip = parts[1];

                        if (ip == null || ip.isEmpty()) {
                            throw new MissingIpAddressException("MissingIpAddressException: Server IP Address was not provided.");
                        }

                        User member = UserFactory.createUser(parts[2], parts[3],  parts[4], parts[5], parts[6]);
                        ResourceGroup resourceGroup = Database.getInstance().findResourceGroupByIpAddress(ip);
                        if (resourceGroup != null) {
                            Database.getInstance().addMemberIntoResourceGroup(resourceGroup, member);
                            writer.println("ADD MEMBER: " + ip + ": name = " + member.getName() + " && role = " +  member.getRole());
                        }
                    } catch (MissingIpAddressException | UserException e) {
                        writer.println("ADD MEMBER: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                } else if (parts[0].equals("FIND MEMBER")) {
                    try {
                        String ip = parts[1];

                        if (ip == null || ip.isEmpty()) {
                            throw new MissingIpAddressException("MissingIpAddressException: Server IP Address was not provided.");
                        }

                        User member = UserFactory.createUser(parts[2],  parts[3],  parts[4], parts[5], parts[6]);
                        ResourceGroup resourceGroup =  Database.getInstance().findResourceGroupByIpAddress(ip);

                        if (resourceGroup == null) {
                            writer.println("FIND MEMBER: Group not found: ipAddress = " + ip);
                        } else {
                            member = Database.getInstance().findMemberInResourceGroup(resourceGroup, member);

                            if (member == null) {
                                writer.println("FIND MEMBER: Member not found: ipAddress = " + ip +
                                        ": name = " + parts[2] + " && role = " +  parts[3]);
                            } else {
                                writer.println("FIND MEMBER: " + ip +
                                        ": name = " + member.getName() + " && role = " +  member.getRole());
                            }
                        }
                    } catch (MissingIpAddressException | UserException e) {
                        writer.println("FIND MEMBER: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                } else if (parts[0].equals("REMOVE MEMBER")) {
                    try {
                        String ip = parts[1];

                        if (ip == null || ip.isEmpty()) {
                            throw new MissingIpAddressException("MissingIpAddressException: Server IP Address was not provided.");
                        }

                        User member = UserFactory.createUser(parts[2],  parts[3],  parts[4], parts[5], parts[6]);
                        ResourceGroup resourceGroup =  Database.getInstance().findResourceGroupByIpAddress(ip);

                        if (resourceGroup == null) {
                            writer.println("REMOVE MEMBER: Group not found: ipAddress = " + ip);
                        } else if (Database.getInstance().removeMemberInResourceGroup(resourceGroup, member)) {
                            writer.println("REMOVE MEMBER: " + ip +
                                    ": name = " + member.getName() + " && role = " +  member.getRole());
                        } else {
                            writer.println("REMOVE MEMBER: Member not found: ipAddress = " + ip +
                                    ": name = " + parts[2] + " && role = " +  parts[3]);
                        }
                    } catch (MissingIpAddressException | UserException e) {
                        writer.println("REMOVE MEMBER: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadListeners(String filePath) {
        String inputPath = filePath + ".in";
        String outputPath = filePath + ".out";

        try (BufferedReader br = new BufferedReader(new FileReader(inputPath));
             PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            String line = br.readLine();
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split("\\|", -1);

                if (parts[0].equals("ADD EVENT")) {
                    try {
                        AlertType alertType = AlertType.valueOf(parts[1]);
                        Severity severity = Severity.valueOf(parts[2]);
                        String ipAddress = parts[3];
                        String message = parts[4];

                        if (ipAddress == null || ipAddress.isEmpty()) {
                            throw new  MissingIpAddressException("MissingIpAddressException: IP address was not provided.");
                        }

                        writer.println("ADD EVENT: " + ipAddress + ": type = " + alertType +
                                " && severity = " + severity + " && message = " + message);

                        ResourceGroup resourceGroup =  Database.getInstance().findResourceGroupByIpAddress(ipAddress);

                        if (resourceGroup != null) {
                            Alert alert = new Alert(alertType, severity, message, ipAddress);
                            resourceGroup.setLastAlert(alert);
                        }
                    } catch (MissingIpAddressException e) {
                        writer.println("ADD EVENT: " + e.getMessage() + " ## line no: " + lineNumber);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}