import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class lab6_4 {

    public static void main(String[] args) {

        // สร้างหน้าต่างหลัก
        JFrame f = new JFrame("Button with Image");
        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // โหลดรูปภาพต้นฉบับ
        ImageIcon pic1 = new ImageIcon("pic1.jpg");

        // ย่อรูปสำหรับปุ่ม
        Image img = pic1.getImage();
        Image scaledImg = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        // สร้างปุ่มพร้อมรูปภาพ
        JButton b1 = new JButton(scaledIcon);
        b1.setPreferredSize(new Dimension(150, 150));

        // เมื่อคลิกปุ่ม
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // สร้างหน้าต่างใหม่สำหรับรูปใหญ่
                JFrame imgFrame = new JFrame("Large Image");
                imgFrame.setSize(500, 500);
                imgFrame.setLocationRelativeTo(null);

                // แสดงรูปขนาดใหญ่
                JLabel label = new JLabel(pic1);
                label.setHorizontalAlignment(JLabel.CENTER);

                imgFrame.add(new JScrollPane(label));
                imgFrame.setVisible(true);
            }
        });

        // จัด layout และเพิ่มปุ่ม
        f.setLayout(new FlowLayout());
        f.add(b1);

        // แสดงหน้าต่างหลัก
        f.setVisible(true);
    }
}
