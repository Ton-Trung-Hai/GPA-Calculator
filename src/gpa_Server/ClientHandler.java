/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gpa_Server;

/**
 *
 * @author Lenovo
 */
import gpa_calculator.GPA_Calculator;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class ClientHandler implements Runnable {
    private static final double MAX_GPA = 4.0;

    private final Socket clientSocket;

    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try (
                Socket socket = clientSocket;
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream(),
                                StandardCharsets.UTF_8
                        )
                );
                BufferedWriter output = new BufferedWriter(
                        new OutputStreamWriter(
                                socket.getOutputStream(),
                                StandardCharsets.UTF_8
                        )
                )
        ) {
            // Đọc một dòng yêu cầu từ client
            String request = input.readLine();

            if (request == null) {
                return;
            }

            String response = processRequest(request);

            // Gửi một dòng kết quả về client
            output.write(response);
            output.newLine();
            output.flush();

        } catch (IOException e) {
            System.err.println("Lỗi khi xử lý client: " + e.getMessage());
        }
    }

    private String processRequest(String request) {
        String[] fields = request.trim().split("\\|", -1);

        // Kiểm tra lệnh và số lượng dữ liệu
        if (fields.length != 5 || !fields[0].equalsIgnoreCase("CALC")) {
            return "ERR|BAD_REQUEST|Sai định dạng yêu cầu";
        }

        try {
            double currentGpa = Double.parseDouble(fields[1].trim());
            int completedCredits = Integer.parseInt(fields[2].trim());
            int totalCredits = Integer.parseInt(fields[3].trim());
            double targetGpa = Double.parseDouble(fields[4].trim());

            // Kiểm tra GPA hợp lệ
            if (!Double.isFinite(currentGpa)
                    || !Double.isFinite(targetGpa)
                    || currentGpa < 0
                    || currentGpa > MAX_GPA
                    || targetGpa < 0
                    || targetGpa > MAX_GPA) {
                return "ERR|INVALID_GPA|GPA phải nằm trong khoảng 0 đến 4";
            }

            // Kiểm tra tín chỉ hợp lệ
            if (totalCredits <= 0
                    || completedCredits < 0
                    || completedCredits > totalCredits) {
                return "ERR|INVALID_CREDITS|Số tín chỉ không hợp lệ";
            }

            // Nếu GPA hiện tại đã đạt mục tiêu
            if (currentGpa >= targetGpa) {
                return "OK|0.00|ALREADY_MET|Bạn đã đạt GPA mục tiêu";
            }

            int remainingCredits = totalCredits - completedCredits;

            // Đã học hết tín chỉ nhưng vẫn chưa đạt mục tiêu
            if (remainingCredits == 0) {
                return "OK|N/A|IMPOSSIBLE|Đã hết tín chỉ và chưa đạt GPA mục tiêu";
            }

            // Gọi class tính GPA
            double requiredGpa = GPA_Calculator.calculate(
                    currentGpa,
                    completedCredits,
                    totalCredits,
                    targetGpa
            );

            // Kiểm tra GPA cần đạt có vượt thang điểm tối đa không
            if (requiredGpa > MAX_GPA) {
                return String.format(
                        Locale.US,
                        "OK|%.2f|IMPOSSIBLE|Cần GPA %.2f nhưng mức tối đa là %.2f",
                        requiredGpa,
                        requiredGpa,
                        MAX_GPA
                );
            }

            return String.format(
                    Locale.US,
                    "OK|%.2f|FEASIBLE|Cần đạt ít nhất GPA %.2f trong phần tín chỉ còn lại",
                    requiredGpa,
                    requiredGpa
            );

        } catch (NumberFormatException e) {
            return "ERR|INVALID_NUMBER|Dữ liệu GPA hoặc tín chỉ không phải số hợp lệ";
        }
    }}
