package Baitap;

public class GradeClassifier {
    public static String classifyGrade (double score) {
        if (score < 0 || score > 10) {
            return "Điểm không hợp lệ!";
        }
        else if (score >= 9) {
            return "Xuất sắc";
        }
        else if (score >= 8) {
            return "Giỏi";
        }
        else if (score >= 6.5) {
            return "Khá";
        }
        else if (score >= 5) {
            return "Trung bình";
        }
        else {
            return "Yếu";
        }
    }
}
