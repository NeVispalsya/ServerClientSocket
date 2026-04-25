package com.hmCS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client2 {
    private static final String HOST = "localhost";
    private static final int PORT = 8080;

    public void startClient(){
        try(Socket socket = new Socket(HOST, PORT)){
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            output.println("Hello, Server!");

            String response = input.readLine();
            System.out.println("Server response: " + response);
            Scanner scanner = new Scanner(System.in);

            while (true) {
                String msg = scanner.nextLine();
                output.println(msg);

                if (msg.equals("exit")) break;

                System.out.println(input.readLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    static void main() {
        Client2  client2 = new Client2();
        client2.startClient();
    }
}
