/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gpa_Server;

/**
 *
 * @author Lenovo
 */
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GpaServer {
    private static final int PORT = 5000;
    private static final int MAX_CLIENTS = 10;

    public static void main(String[] args) {
        ExecutorService threadPool =
                Executors.newFixedThreadPool(MAX_CLIENTS);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("GPA Server đang chạy tại cổng " + PORT);

            while (true) {
                // Chờ một client kết nối
                Socket clientSocket = serverSocket.accept();

                System.out.println(
                        "Client kết nối từ: "
                                + clientSocket.getInetAddress().getHostAddress()
                );

                // Giao kết nối này cho một luồng xử lý
                threadPool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            System.err.println("Lỗi server: " + e.getMessage());
        } finally {
            threadPool.shutdown();
        }
    }
}
