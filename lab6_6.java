import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class lab6_6 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("แกลเลอรีรูปภาพ");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // รายชื่อไฟล์รูป (อย่างน้อย 5 รูป)
        String[] images = {
                "pic1.jpg",
                "pic3.jpg",
                "picture1.jpg",
                "picture2.jpg",
                "pic2.jpg"
        };

        for (String path : images) {

            // โหลดและย่อรูปสำหรับแสดงในแกลเลอรี
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(img));

            // เมื่อคลิกรูป
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(label);
        }

        frame.add(panel);
        frame.setVisible(true);
    }

    // แสดงรูปขนาดใหญ่ (800x800)
    private static void showLargeImage(String path) {
        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");
        imgFrame.setSize(800, 800);
        imgFrame.setLocationRelativeTo(null);

        ImageIcon icon = new ImageIcon(path);

        // ปรับขนาดรูปให้ ~800x800
        Image img = icon.getImage().getScaledInstance(
                800, 800, Image.SCALE_SMOOTH);

        JLabel imgLabel = new JLabel(new ImageIcon(img));
        imgLabel.setHorizontalAlignment(JLabel.CENTER);

        imgFrame.add(new JScrollPane(imgLabel));
        imgFrame.setVisible(true);
    }

}

