import javax.swing.*;
import java.awt.Dimension;

// Lớp Main: tạo cửa sổ game (JFrame) và gắn GamePanel vào
public class Main extends JFrame {
    // Panel chứa game (vẽ, cập nhật logic...)
    private GamePanel gamePanel = new GamePanel();

    // Constructor: thiết lập cửa sổ game
    public Main() {
        this.setTitle("ArkanoidGame");    // Tiêu đề cửa sổ
        this.add(gamePanel);              // Thêm panel game vào JFrame
        this.pack();                      // Điều chỉnh kích thước JFrame theo GamePanel
        this.setResizable(false);         // Không cho phép thay đổi kích thước cửa sổ
        this.setLocationRelativeTo(null); // Đặt cửa sổ ra giữa màn hình
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Đóng cửa sổ = thoát chương trình
        this.setVisible(true);            // Hiển thị cửa sổ
    }

    // Hàm main: điểm bắt đầu chương trình
    public static void main(String[] args) {
        new Main(); // Tạo cửa sổ game và chạy game

        // ⚠️ Dòng dưới KHÔNG cần thiết, vì bạn đã tạo gamePanel trong Main rồi
        // Nó sẽ tạo thêm một GamePanel thừa mà không gắn vào JFrame nào cả
        GamePanel gamePanel = new GamePanel();
    }
}
