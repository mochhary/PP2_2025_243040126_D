/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas1;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

/**
 *
 * @author hary
 */
public class Tugas1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            public void run(){
                JFrame frame = new JFrame("Border Layout");
                frame.setSize(400, 300);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
                /* 1. Atur Layout Manager ke Border Layout
                    Sebenarnya ini tidak perlu, karena secara default
                    BorderLayout adalah LayoutManager
                */
                BorderLayout layout = new BorderLayout();
                frame.setLayout(layout);
                
                // 2. Buat Komponen
                JLabel label = new JLabel("Label ini ada di atas (NORTH)", JLabel.CENTER);
                JButton buttonSouth = new JButton("Tombol ini ada di bawah (SOUTH)");
                JButton buttonWest = new JButton("WEST");
                JButton buttonCenter = new JButton("CENTER");
                JButton buttonEast = new JButton("EAST");
                
                // 3. Tambahkan Aksi(ActionListener) ke Tombol
                buttonSouth.addActionListener(e -> {
                    label.setText("Tombol SOUTH di Klik!");
                });
                buttonWest.addActionListener(e -> {
                    label.setText("Tombol WEST di Klik!");
                });
                buttonCenter.addActionListener(e -> {
                    label.setText("Tombol CENTER di Klik!");
                });
                buttonEast.addActionListener(e -> {
                    label.setText("Tombol EAST di Klik!");
                });
                
                // 4. Tambahkan komponen ke frame dengan posisi
                frame.add(label, layout.NORTH);
                frame.add(buttonSouth, layout.SOUTH);
                frame.add(buttonWest, layout.WEST);
                frame.add(buttonCenter, layout.CENTER);
                frame.add(buttonEast, layout.EAST);
                
                frame.setVisible(true);
                
            }
        });
    }
    
}
