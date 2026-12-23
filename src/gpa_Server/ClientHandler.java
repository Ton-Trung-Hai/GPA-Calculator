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
import Server.Server;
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
                Socket socket = clientSocket; BufferedReader input = new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream(),
                                StandardCharsets.UTF_8
                        )
                ); BufferedWriter output = new BufferedWriter(
                        new OutputStreamWriter(
                                socket.getOutputStream(),
                                StandardCharsets.UTF_8
                        )
                )) {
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
        if (fields.length != 6 || !fields[0].equalsIgnoreCase("CALC")) {
            return "ERR|BAD_REQUEST|Sai định dạng yêu cầu";
        }

        try {
            double currentGpa = Double.parseDouble(fields[1].trim());
            int completedCredits = Integer.parseInt(fields[2].trim());
            int totalCredits = Integer.parseInt(fields[3].trim());
            String classification = fields[4].trim();
            String program = fields[5].trim();
            // Kiểm tra GPA hợp lệ
            if (!Double.isFinite(currentGpa)
                    || currentGpa < 0 || currentGpa > 4) {
                return "ERR|INVALID_GPA|GPA phải nằm trong khoảng 0 đến 4";
            }

            // Kiểm tra tín chỉ hợp lệ
            if (totalCredits <= 0
                    || completedCredits < 0
                    || completedCredits > totalCredits) {
                return "ERR|INVALID_CREDITS|Số tín chỉ không hợp lệ";
            }
            int programCreditLimit;
            switch (program) {
                case "Kỹ sư":
                    programCreditLimit = 150;
                    break;
                case "Cử nhân":
                    programCreditLimit = 125;
                    break;
                case "Đặc thù":
                    programCreditLimit = 160;
                    break;
                default:
                    return "ERR|INVALID_PROGRAM|Chương trình đào tạo không hợp lệ";
            }

            if (totalCredits != programCreditLimit) {
                return "ERR|INVALID_CREDITS|Tổng tín chỉ phải bằng "
                        + programCreditLimit
                        + " đối với chương trình "
                        + program;
            }

            int remainingCredits = totalCredits - completedCredits;

            // Đã học hết tín chỉ nhưng vẫn chưa đạt mục tiêu
            if (remainingCredits == 0) {
                return "OK|N/A|IMPOSSIBLE|Đã hết tín chỉ và chưa đạt GPA mục tiêu";
            }

            // Gọi class tính GPA
            Server.KetQua ketQua = Server.tinh(
                    currentGpa,
                    completedCredits,
                    remainingCredits, // số tín chỉ còn lại, không phải tổng tín chỉ
                    classification, // ví dụ: "Khá", "Giỏi", "Xuất sắc"
                    program // "Kỹ sư", "Cử nhân" hoặc "Đặc thù"
            );

            double requiredGpa = ketQua.getGpaCanDatPhanConLai();

            // Kiểm tra GPA cần đạt có vượt thang điểm tối đa không
            String khaThi = requiredGpa <= 4.0
                    ? "FEASIBLE"
                    : "IMPOSSIBLE";

            return String.format(
                    Locale.US,
                    "OK|%.2f|%s|%.1f|%s|%s",
                    requiredGpa,
                    khaThi,
                    ketQua.getSoKyUocTinh(),
                    ketQua.getDanhGia(),
                    ketQua.getKhuyenNghi()
            );

        } catch (NumberFormatException e) {
            return "ERR|INVALID_NUMBER|Dữ liệu GPA hoặc tín chỉ không phải số hợp lệ";
        }

    }

}
