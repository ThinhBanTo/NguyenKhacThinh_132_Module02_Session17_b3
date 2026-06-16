package Session17.b3;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BookManager manager = new BookManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== QUẢN LÝ THƯ VIỆN ===");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị tất cả sách");
            System.out.println("3. Cập nhật thông tin sách");
            System.out.println("4. Xóa sách");
            System.out.println("5. Tìm kiếm theo tác giả");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choiceStr = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ.");
                continue;
            }

            switch (choice) {
                case 1: handleAddBook(); break;
                case 2: manager.listAllBooks(); break;
                case 3: handleUpdateBook(); break;
                case 4: handleDeleteBook(); break;
                case 5: handleFindBooks(); break;
                case 0:
                    System.out.println("Đã thoát ứng dụng!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void handleAddBook() {
        try {
            String title = inputRequiredString("Nhập tiêu đề sách: ");
            String author = inputRequiredString("Nhập tên tác giả: ");
            int year = inputRequiredInt("Nhập năm xuất bản: ");
            double price = inputRequiredDouble("Nhập giá sách: ");
            manager.addBook(new Book(title, author, year, price));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleUpdateBook() {
        try {
            int id = inputRequiredInt("Nhập ID sách cần sửa: ");
            String title = inputRequiredString("Nhập tiêu đề mới: ");
            String author = inputRequiredString("Nhập tác giả mới: ");
            int year = inputRequiredInt("Nhập năm xuất bản mới: ");
            double price = inputRequiredDouble("Nhập giá mới: ");
            manager.updateBook(id, new Book(title, author, year, price));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleDeleteBook() {
        try {
            int id = inputRequiredInt("Nhập ID sách cần xóa: ");
            manager.deleteBook(id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleFindBooks() {
        try {
            String author = inputRequiredString("Nhập tên tác giả cần tìm: ");
            manager.findBooksByAuthor(author);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static String inputRequiredString(String prompt) throws Exception {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) throw new Exception("Lỗi: Không được để trống!");
        return input;
    }

    private static int inputRequiredInt(String prompt) throws Exception {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new Exception("Lỗi: Phải nhập số nguyên!");
        }
    }

    private static double inputRequiredDouble(String prompt) throws Exception {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new Exception("Lỗi: Phải nhập số thực!");
        }
    }
}