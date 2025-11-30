package poo;
import javax.swing.*;

public class LeitorImagem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Imagem no Swing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        ImageIcon icon = new ImageIcon("ike.png");
        JLabel label = new JLabel(icon);

        frame.add(label);
        frame.setVisible(true);
    }
}
