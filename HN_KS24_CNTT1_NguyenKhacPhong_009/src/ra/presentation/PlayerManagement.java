package ra.presentation;
import ra.business.PlayerBusiness;
import ra.entity.ChessPlayer;
import java.util.Scanner;

public class PlayerManagement {
    public static void Player(String[] args) {

        Scanner sc = new Scanner(System.in);
        ra.business.PlayerBusiness sb = new ra.business.PlayerBusiness();
        int choice;
        while (true) {
            System.out.println("1.Hiển thị danh sách toàn bộ cờ thủ ");
            System.out.println("1.Hiển thị danh sách toàn bộ cờ thủ ");
            System.out.println("2.Thêm mới cờ thủ");
            System.out.println("3.Cập nhật thông tin sinh viên theo mã cờ thủ");
            System.out.println("4.Xóa sinh viên theo mã cờ thủ");
            System.out.println("5.Tìm kiếm cờ thủ theo tên");
            System.out.println("6.Lọc danh sách cờ thủ xuất sắc(Elo>=1500)");
            System.out.println("7.Sắp xếp danh sách sinh viên giảm dần theo Elo ");
            System.out.println("8.Thoát lựa chọn của bạn:");
            String line = sc.nextLine();
            try{
                choice = Integer.parseInt(line.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Lựa chọn không hợp lệ, vui lòng nhập số. Thử lại.");
                continue;
            }
            switch (choice){
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:

                    int choiceToQuit;
                    System.out.println("1.Thoát" +
                            "2.Không");
                    choiceToQuit = Integer.parseInt(line.trim());
                    if(choiceToQuit==1){
                        System.out.println("Thoát thành công");
                        break;
                    }else {
                        System.out.println("Ngừng Thoát");
                        continue;
                    }
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng nhập số. Thử lại.");
            }
        }

    }


}
