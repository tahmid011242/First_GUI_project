import javax.swing.*;
import java.awt.*;

public class gui {
    public gui() {

        JFrame frame = new JFrame();


        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));


        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);


        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);


        JLabel label = new JLabel("Welcome to our GUI!");
        JButton button = new JButton("O P E N");


        layout.setHorizontalGroup(
                layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(label)
                                .addComponent(button))
        );
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(label)
                        .addComponent(button)
        );


        frame.add(panel, BorderLayout.CENTER);


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("Tahmid");
        frame.pack();
        frame.setLocationRelativeTo(null); // স্ক্রিনের মাঝে দেখাবে
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new gui();
    }
}
