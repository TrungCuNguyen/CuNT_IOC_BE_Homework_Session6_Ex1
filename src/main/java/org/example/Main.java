package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] markArray = new double[100];
        int currentStudentLength = 0;
        int choice;
        do {
            System.out.println("\n******************QUẢN LÝ ĐIỂM SV******************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số từ 1 đến 8!");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên muốn thêm: ");
                    int n;
                    try {
                        n = Integer.parseInt(scanner.nextLine());
                        if (n <= 0) {
                            System.out.println("Số lượng phải lớn hơn 0!");
                            return;
                        }
                        if (currentStudentLength + n > markArray.length) {
                            System.out.println("Bộ nhớ đầy! Không thể nhập thêm vượt quá " + markArray.length + " sinh viên.");
                            return;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Số lượng không hợp lệ!");
                        return;
                    }

                    for (int i = 0; i < n; i++) {
                        while (true) {
                            try {
                                System.out.print("Nhập điểm cho sinh viên thứ " + (currentStudentLength + 1) + " (thang điểm 10): ");
                                double mark = Double.parseDouble(scanner.nextLine());
                                if (mark >= 0 && mark <= 10) {
                                    markArray[currentStudentLength] = mark;
                                    currentStudentLength++; // Tăng số lượng phần tử thực tế lên
                                    break;
                                } else {
                                    System.out.println("Điểm phải nằm trong đoạn [0, 10]. Xin nhập lại!");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Điểm số không hợp lệ. Xin nhập lại!");
                            }
                        }
                    }
                    System.out.println("Đã thêm thành công!");
                    break;
                case 2:
                    if (currentStudentLength == 0) {
                        System.out.println("Danh sách điểm trống!");
                        return;
                    }
                    System.out.println("--- DANH SÁCH ĐIỂM SINH VIÊN ---");
                    for (int i = 0; i < currentStudentLength; i++) {
                        System.out.printf("Sinh viên %d: %.2f\n", (i + 1), markArray[i]);
                    }
                    break;
                case 3:
                    if (currentStudentLength == 0) {
                        System.out.println("Danh sách điểm trống!");
                        return;
                    }
                    double total = 0;
                    for (int i = 0; i < currentStudentLength; i++) {
                        total += markArray[i];
                    }
                    double dtb = total / currentStudentLength;
                    System.out.printf("Điểm trung bình của cả lớp là: %.2f\n", dtb);
                    break;
                case 4:
                    if (currentStudentLength == 0) {
                        System.out.println("Danh sách điểm trống!");
                        return;
                    }
                    double max = markArray[0];
                    double min = markArray[0];

                    for (int i = 1; i < currentStudentLength; i++) {
                        if (markArray[i] > max) {
                            max = markArray[i];
                        }
                        if (markArray[i] < min) {
                            min = markArray[i];
                        }
                    }
                    System.out.printf("Điểm cao nhất: %.2f\n", max);
                    System.out.printf("Điểm thấp nhất: %.2f\n", min);
                    break;
                case 5:
                    if (currentStudentLength == 0) {
                        System.out.println("Danh sách điểm trống!");
                        return;
                    }
                    int passStudent = 0;
                    int failStudent = 0;
                    for (int i = 0; i < currentStudentLength; i++) {
                        if (markArray[i] >= 5.0) {
                            passStudent++;
                        } else {
                            failStudent++;
                        }
                    }
                    System.out.println("Số sinh viên ĐẠT (đạt >= 5.0): " + passStudent);
                    System.out.println("Số sinh viên TRƯỢT (dưới 5.0): " + failStudent);
                    break;
                case 6:
                    if (currentStudentLength == 0) {
                        System.out.println("Danh sách điểm trống!");
                        return;
                    }
                    // Thuật toán sắp xếp đổi chỗ trực tiếp trên số lượng phần tử thực tế
                    for (int i = 0; i < currentStudentLength - 1; i++) {
                        for (int j = i + 1; j < currentStudentLength; j++) {
                            if (markArray[i] > markArray[j]) {
                                double temp = markArray[i];
                                markArray[i] = markArray[j];
                                markArray[j] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp danh sách điểm tăng dần. Chọn chức năng số 2 để in ra xem.");
                    break;
                case 7:
                    if (currentStudentLength == 0) {
                        System.out.println("Danh sách điểm trống!");
                        return;
                    }
                    int goodCount = 0;
                    int excellentCount = 0;
                    for (int i = 0; i < currentStudentLength; i++) {
                        if (markArray[i] >= 9.0) {
                            excellentCount++;
                        } else if (markArray[i] >= 8.0) {
                            goodCount++;
                        }
                    }
                    System.out.println("Số sinh viên GIỎI (8.0 -> dưới 9.0): " + goodCount);
                    System.out.println("Số sinh viên XUẤT SẮC (9.0 -> 10.0): " + excellentCount);
                    break;
                case 8:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!");
            }
        } while (choice != 8);
    }
}