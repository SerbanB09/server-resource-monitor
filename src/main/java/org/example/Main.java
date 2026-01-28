package org.example;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        String pathType = args[0];

        if (pathType.equalsIgnoreCase("servers")) {
            String filePath = args[1];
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
                            User owner = null;
                            String name = parts[9], role = parts[10], email = parts[11], department = parts[12];

                            if (role.equals("Admin")) {
                                owner = new Admin(name, role, email, department, Integer.parseInt(parts[13]));
                            } else if (role.equals("Operator")) {
                                owner = new Operator(name, role, email, department);
                            }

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
    }
}