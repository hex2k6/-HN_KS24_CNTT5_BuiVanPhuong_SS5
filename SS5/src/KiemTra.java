import java.util.Scanner;
import java.util.regex.Pattern;

public class KiemTra {

    static final int MAX = 100;
    static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] mssvList = new String[MAX];
        int count = 0;
        int choice;
        do {
            showMenu();
            System.out.print("Chọn chức năng: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    displayList(mssvList, count);
                    break;

                case 2:
                    count = addMSSV(scanner, mssvList, count);
                    break;

                case 3:
                    updateMSSV(scanner, mssvList, count);
                    break;

                case 4:
                    count = deleteMSSV(scanner, mssvList, count);
                    break;

                case 5:
                    searchMSSV(scanner, mssvList, count);
                    break;

                case 0:
                    System.out.println("Thoát chương trình");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }

        } while (choice != 0);

        scanner.close();
    }

    static void showMenu() {
        System.out.println("\n====== QUẢN LÝ MSSV ======");
        System.out.println("1. Hiển thị danh sách MSSV");
        System.out.println("2. Thêm MSSV mới");
        System.out.println("3. Cập nhật MSSV");
        System.out.println("4. Xóa MSSV");
        System.out.println("5. Tìm kiếm MSSV");
        System.out.println("0. Thoát");
    }

    // Hiển thị
    static void displayList(String[] arr, int count) {
        if (count == 0) {
            System.out.println("Danh sách MSSV trống");
            return;
        }

        System.out.println("Danh sách MSSV:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + arr[i]);
        }
    }

    // Thêm
    static int addMSSV(Scanner scanner, String[] arr, int count) {
        if (count >= MAX) {
            System.out.println("Mảng đầy ");
            return count;
        }

        String mssv;
        while (true) {
            System.out.print("Nhập MSSV mới: ");
            mssv = scanner.nextLine();

            if (Pattern.matches(MSSV_REGEX, mssv)) {
                break;
            }
            System.out.println(" MSSV sai nhập theo --> (VD: B2101234)");
        }

        arr[count] = mssv;
        count++;
        System.out.println(" Thêm thành công");

        return count;
    }

    // Cập nhật
    static void updateMSSV(Scanner scanner, String[] arr, int count) {
        if (count == 0) {
            System.out.println("Danh sách trống");
            return;
        }

        System.out.print("Nhập vị trí muốn sửa (1 - " + count + "): ");
        int index = scanner.nextInt();
        scanner.nextLine();

        if (index < 1 || index > count) {
            System.out.println(" Vị trí không hợp lệ");
            return;
        }

        String newMSSV;
        while (true) {
            System.out.print("Nhập MSSV mới: ");
            newMSSV = scanner.nextLine();

            if (Pattern.matches(MSSV_REGEX, newMSSV)) {
                break;
            }
            System.out.println(" MSSV sai nhập theo --> (VD: B2101234)");
        }

        arr[index - 1] = newMSSV;
        System.out.println("Cập nhật thành công");
    }

    // Xóa
    static int deleteMSSV(Scanner scanner, String[] arr, int count) {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return count;
        }

        System.out.print("Nhập MSSV cần xóa: ");
        String target = scanner.nextLine();

        int pos = -1;
        for (int i = 0; i < count; i++) {
            if (arr[i].equalsIgnoreCase(target)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Không tìm thấy ");
            return count;
        }

        // Dồn mảng
        for (int i = pos; i < count - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[count - 1] = null;
        count--;

        System.out.println("Xóa thành công");
        return count;
    }

    // Tìm kiếm
    static void searchMSSV(Scanner scanner, String[] arr, int count) {
        if (count == 0) {
            System.out.println(" Danh sách trống");
            return;
        }

        System.out.print("Nhập bạn muốn tìm: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (arr[i].toLowerCase().contains(keyword)) {
                System.out.println((i + 1) + ". " + arr[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có MSSV bạn tìm");
        }
    }
}
