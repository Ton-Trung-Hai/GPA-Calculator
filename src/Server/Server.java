package Server;

import java.util.HashMap;
import java.util.Map;

public class Server {

    // Mốc mẫu; thay bằng bảng xếp loại chính thức của trường.
    private static final Map<String, Double> MOC_XEP_LOAI
            = new HashMap<String, Double>();

    static {
        MOC_XEP_LOAI.put("Trung bình", 2.00);
        MOC_XEP_LOAI.put("Khá", 2.50);
        MOC_XEP_LOAI.put("Giỏi", 3.20);
        MOC_XEP_LOAI.put("Xuất sắc", 3.60);
    }

    public static KetQua tinh(
            double gpaHienTai,
            double tinChiDaHoanThanh,
            double tinChiConLai,
            String xepLoaiMongMuon,
            String chuongTrinh) {

        if (gpaHienTai < 0 || gpaHienTai > 4) {
            throw new IllegalArgumentException(
                    "GPA hiện tại phải từ 0 đến 4."
            );
        }

        if (tinChiDaHoanThanh < 0 || tinChiConLai <= 0) {
            throw new IllegalArgumentException(
                    "Tín chỉ đã hoàn thành phải >= 0 "
                    + "và tín chỉ còn lại phải > 0."
            );
        }

        Double gpaMucTieu = MOC_XEP_LOAI.get(xepLoaiMongMuon);

        if (gpaMucTieu == null) {
            throw new IllegalArgumentException(
                    "Xếp loại mục tiêu không hợp lệ."
            );
        }

        double tongTinChi = tinChiDaHoanThanh + tinChiConLai;

        double gpaCanDat = (gpaMucTieu * tongTinChi
                - gpaHienTai * tinChiDaHoanThanh) / tinChiConLai;

        double tinChiMoiKy;

        if ("Kỹ sư".equals(chuongTrinh)) {
            tinChiMoiKy = 9.38;
        } else if ("Cử nhân".equals(chuongTrinh)) {
            tinChiMoiKy = 8.93;
        } else if ("Đặc thù".equals(chuongTrinh)) {
            tinChiMoiKy = 8.89;
        } else {
            throw new IllegalArgumentException(
                    "Chương trình phải là Kỹ sư, Cử nhân hoặc Đặc thù."
            );
        }

        double soKyUocTinh = tinChiConLai / tinChiMoiKy;

        String danhGia;
        if (gpaCanDat <= 0) {
            danhGia = "Bạn đã đạt mốc GPA mục tiêu theo phép tính hiện tại.";
        } else if (gpaCanDat <= 4.0) {
            danhGia = "Có thể đạt được nếu duy trì mức GPA yêu cầu.";
        } else {
            danhGia = "Không khả thi nếu GPA tối đa là 4.0.";
        }

        String khuyenNghi;
        if (gpaCanDat <= 2.0) {
            khuyenNghi = "Duy trì kết quả học tập ổn định";
        } else if (gpaCanDat <= 2.8) {
            khuyenNghi = "Cải thiện các môn điểm còn thấp";
        } else if (gpaCanDat <= 3.5) {
            khuyenNghi
                    = "Tăng thời gian ôn tập, ưu tiên môn nhiều tín chỉ";
        } else if (gpaCanDat <= 3.8) {
            khuyenNghi
                    = "Ưu tiên môn cần nhiều tín chỉ, cố gắng đạt A ở tất cả môn";
        } else if (gpaCanDat <= 4.0) {
            khuyenNghi = "Hết cứu";
        } else {
            khuyenNghi
                    = "GPA cần đạt vượt quá 4.0; hãy cân nhắc điều chỉnh mục tiêu";
        }

        return new KetQua(
                gpaMucTieu,
                gpaCanDat,
                tinChiMoiKy,
                soKyUocTinh,
                danhGia,
                khuyenNghi
        );
    }

    public static class KetQua {

        private final double gpaMucTieu;
        private final double gpaCanDatPhanConLai;
        private final double tinChiTrungBinhMoiKy;
        private final double soKyUocTinh;
        private final String danhGia;
        private final String khuyenNghi;

        public KetQua(
                double gpaMucTieu,
                double gpaCanDatPhanConLai,
                double tinChiTrungBinhMoiKy,
                double soKyUocTinh,
                String danhGia,
                String khuyenNghi) {
            this.gpaMucTieu = gpaMucTieu;
            this.gpaCanDatPhanConLai = gpaCanDatPhanConLai;
            this.tinChiTrungBinhMoiKy = tinChiTrungBinhMoiKy;
            this.soKyUocTinh = soKyUocTinh;
            this.danhGia = danhGia;
            this.khuyenNghi = khuyenNghi;
        }

        public double getGpaMucTieu() {
            return gpaMucTieu;
        }

        public double getGpaCanDatPhanConLai() {
            return gpaCanDatPhanConLai;
        }

        public double getTinChiTrungBinhMoiKy() {
            return tinChiTrungBinhMoiKy;
        }

        public double getSoKyUocTinh() {
            return soKyUocTinh;
        }

        public String getDanhGia() {
            return danhGia;
        }

        public String getKhuyenNghi() {
            return khuyenNghi;
        }
    }
}
