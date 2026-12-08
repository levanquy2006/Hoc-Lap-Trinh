import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa thông tin sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Tìm kiếm sinh viên");
            System.out.println("5. Hiển thị danh sách sinh viên");
            System.out.println("0. Thoát");

            int choice = readInt("Chọn chức năng: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    editStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    displayStudents(students);
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    // Thêm sinh viên mới
    private static void addStudent() {
        int id = readInt("Nhập mã sinh viên: ");

        if (findStudentById(id) != null) {
            System.out.println("Mã sinh viên này đã tồn tại.");
            return;
        }

        String name = readNonEmptyString("Nhập họ tên: ");
        int age = readPositiveInt("Nhập tuổi: ");
        double gpa = readGpa("Nhập điểm trung bình (0-10): ");

        students.add(new Student(id, name, age, gpa));
        System.out.println("Đã thêm sinh viên.");
    }

    // Sửa thông tin sinh viên theo mã
    private static void editStudent() {
        int id = readInt("Nhập mã sinh viên cần sửa: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }

        student.setName(readNonEmptyString("Nhập họ tên mới: "));
        student.setAge(readPositiveInt("Nhập tuổi mới: "));
        student.setGpa(readGpa("Nhập điểm trung bình mới (0-10): "));

        System.out.println("Đã cập nhật thông tin sinh viên.");
    }

    // Xóa sinh viên theo mã
    private static void deleteStudent() {
        int id = readInt("Nhập mã sinh viên cần xóa: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }

        students.remove(student);
        System.out.println("Đã xóa sinh viên.");
    }

    // Tìm sinh viên theo mã hoặc theo tên
    private static void searchStudent() {
        System.out.println("1. Tìm theo mã sinh viên");
        System.out.println("2. Tìm theo tên");
        int choice = readInt("Chọn cách tìm: ");

        if (choice == 1) {
            int id = readInt("Nhập mã sinh viên: ");
            Student student = findStudentById(id);

            if (student == null) {
                System.out.println("Không tìm thấy sinh viên.");
            } else {
                displayStudents(List.of(student));
            }
        } else if (choice == 2) {
            String keyword = readNonEmptyString("Nhập tên cần tìm: ")
                    .toLowerCase(Locale.ROOT);
            ArrayList<Student> results = new ArrayList<>();

            for (Student student : students) {
                if (student.getName().toLowerCase(Locale.ROOT).contains(keyword)) {
                    results.add(student);
                }
            }

            if (results.isEmpty()) {
                System.out.println("Không tìm thấy sinh viên.");
            } else {
                displayStudents(results);
            }
        } else {
            System.out.println("Lựa chọn không hợp lệ.");
        }
    }

    // Hiển thị danh sách sinh viên
    private static void displayStudents(List<Student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("Danh sách sinh viên đang trống.");
            return;
        }

        System.out.printf("%-10s %-25s %-10s %-10s%n",
                "Mã SV", "Họ tên", "Tuổi", "Điểm TB");
        System.out.println("----------------------------------------------------------");

        for (Student student : studentList) {
            System.out.printf("%-10d %-25s %-10d %-10.2f%n",
                    student.getId(),
                    student.getName(),
                    student.getAge(),
                    student.getGpa());
        }
    }

    // Tìm sinh viên trong danh sách bằng mã
    private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    // Đọc số nguyên và yêu cầu nhập lại nếu dữ liệu không hợp lệ
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số nguyên.");
            }
        }
    }

    // Đọc tuổi và yêu cầu tuổi lớn hơn 0
    private static int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);
            if (value > 0) {
                return value;
            }
            System.out.println("Giá trị phải lớn hơn 0.");
        }
    }

    // Đọc điểm trung bình trong khoảng 0 đến 10
    private static double readGpa(String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value >= 0 && value <= 10) {
                    return value;
                }
                System.out.println("Điểm phải nằm trong khoảng 0 đến 10.");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số hợp lệ, ví dụ: 8.5.");
            }
        }
    }

    // Đọc chuỗi và không chấp nhận chuỗi rỗng
    private static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Thông tin không được để trống.");
        }
    }
}

// Lớp mô tả thông tin của một sinh viên
class Student {
    private int id;
    private String name;
    private int age;
    private double gpa;

    public Student(int id, String name, int age, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}
