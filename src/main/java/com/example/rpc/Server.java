package com.example.rpc;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Server {
    private static final int PORT = 9876;

    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(PORT);
        System.out.println("Server listening on port " + PORT);
        byte[] buffer = new byte[1024];
        while (true) {
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            socket.receive(request);
            String received = new String(request.getData(), 0, request.getLength()).trim();
            System.out.println("Received: " + received);
            String[] parts = received.split(",");
            int opId = Integer.parseInt(parts[0]);
            String response;
            switch (opId) {
                case 1: // soma
                    int a = Integer.parseInt(parts[1]);
                    int b = Integer.parseInt(parts[2]);
                    response = "1," + (a + b);
                    break;
                case 2: // subtração
                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);
                    response = "2," + (x - y);
                    break;
                default:
                    response = "0,UNKNOWN_OP";
            }
            byte[] respBytes = response.getBytes();
            DatagramPacket reply = new DatagramPacket(
                    respBytes,
                    respBytes.length,
                    request.getAddress(),
                    request.getPort()
            );
            socket.send(reply);
        }
    }
}

