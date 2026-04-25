package com.hmCS;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Server{

    private static final int PORT = 8080;
    private static AtomicInteger counter = new AtomicInteger(1);

    Set<ClientInfo> socketInfo = ConcurrentHashMap.newKeySet();

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started...");

            while (true) {
                Socket clientSocket = serverSocket.accept();

                String clientName = "client-" + counter.getAndIncrement();
                System.out.println("[SERVER] " + clientName + " join");

                ClientInfo client = new ClientInfo(clientName, clientSocket);
                socketInfo.add(client);
                new Thread(() -> handleClient(client)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void handleClient(ClientInfo clientInfo) {
        try (BufferedReader input = new BufferedReader(new InputStreamReader(clientInfo.getSocket().getInputStream()));
                PrintWriter output = new PrintWriter(clientInfo.getSocket().getOutputStream(), true)) {
            String message;
            while ((message = input.readLine()) != null) {
                System.out.println(clientInfo.getName() + ": " + message);
                if (message.equals("exit")) {
                    System.out.println("[SERVER] " + clientInfo.getName() + " left");
                    socketInfo.remove(clientInfo);
                    break;
                }if(message.equals("online")){
                    System.out.println(clientInfo);
                }
                output.println("Echo: " + message);
            }
            clientInfo.getSocket().close();
        } catch (IOException e) {
            socketInfo.remove(clientInfo);
            e.printStackTrace();
        }
    }
    static void main() {
        Server server = new Server();
        server.startServer();
    }
}
