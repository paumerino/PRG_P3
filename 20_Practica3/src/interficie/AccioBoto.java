package interficie;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class AccioBoto implements ActionListener {
    InterficieDemostracions finestra;
    public AccioBoto(InterficieDemostracions f) {
        finestra = f;
    }

    public void actionPerformed(ActionEvent e) {
        JButton boto = (JButton)e.getSource();
        if (boto.getBackground().equals(Color.WHITE)) {
            boto.setBackground(Color.BLACK);
        } else {
            boto.setBackground(Color.WHITE);
        }
    }
    
}
