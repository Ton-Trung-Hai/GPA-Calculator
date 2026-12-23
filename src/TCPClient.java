
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author haito
 */
public final class TCPClient {

    private static final String SERVER_HOST = "127.0.0.1";
    private static final int SERVER_PORT = 5000;
    private static final int TIMEOUT_MS = 5000;

    private TCPClient() {
    }

    public static String tinhGpa(
            double gpaHienTai,
            int tinChiDaHoanThanh,
            int tongTinChi,
            String xepLoai,
            String chuongTrinh
    ) throws IOException {
        String request = String.format(
                java.util.Locale.US,
                "CALC|%.2f|%d|%d|%s|%s",
                gpaHienTai,
                tinChiDaHoanThanh,
                tongTinChi,
                xepLoai,
                chuongTrinh
        );

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT)) {
            socket.setSoTimeout(TIMEOUT_MS);

            BufferedWriter output = new BufferedWriter(
                    new OutputStreamWriter(
                            socket.getOutputStream(),
                            StandardCharsets.UTF_8
                    )
            );
            BufferedReader input = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );

            output.write(request);
            output.newLine();
            output.flush();

            String response = input.readLine();
            if (response == null) {
                throw new IOException("Server đã đóng kết nối mà không gửi kết quả.");
            }
            return response;
        }
    }
}
