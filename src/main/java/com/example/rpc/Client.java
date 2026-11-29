package com.example.rpc;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
    private static final int SERVER_PORT = 9876;
    private static final String SERVER_HOST = "localhost";
    private static final int TIMEOUT_MS = 2000;

    private static String sendRequest(String request) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        socket.setSoTimeout(TIMEOUT_MS);
        byte[] reqBytes = request.getBytes();
        InetAddress serverAddr = InetAddress.getByName(SERVER_HOST);
        DatagramPacket packet = new DatagramPacket(reqBytes, reqBytes.length, serverAddr, SERVER_PORT);
        socket.send(packet);
        byte[] buffer = new byte[1024];
        DatagramPacket response = new DatagramPacket(buffer, buffer.length);
        socket.receive(response);
        String resp = new String(response.getData(), 0, response.getLength()).trim();
        socket.close();
        return resp;
    }

    public static void main(String[] args) throws Exception {
        // Exemplo: soma (opId=1, a=5, b=7) => "1,5,7"
        String addReq = "1,5,7";
        System.out.println("Request: " + addReq);
        System.out.println("Response: " + sendRequest(addReq));

        // Exemplo: subtração (opId=2, x=10, y=3) => "2,10,3"
        String subReq = "2,10,3";
        System.out.println("Request: " + subReq);
        System.out.println("Response: " + sendRequest(subReq));
    }
}

