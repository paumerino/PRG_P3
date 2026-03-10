package interficie;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import dades.LlistaAssociacions;
import java.awt.*;

public class InterficieDemostracions extends JFrame {

    private static String[] demostracions = { "Associacio A", "Associacio B", "Associacio C" };
    private JPanel panellBotons;
    private JButton[] botonsDemostracio;
    private JTextArea missatgeFons;

    public InterficieDemostracions(LlistaAssociacions associacions){
        super("DEMOSTRACIONS ACTIVES");

        Container meuCont = getContentPane();
        meuCont.setLayout(new BorderLayout());

        // printar colors botons
        AccioBoto accioBoto = new AccioBoto(this); 
        panellBotons = new JPanel(); 
        panellBotons.setLayout(new FlowLayout()); 
        botonsDemostracio = new JButton[demostracions.length]; 
        for (int i = 0; i < demostracions.length; i++) { 
            botonsDemostracio[i]=new JButton(demostracions[i]); 
            botonsDemostracio[i].setBackground(Color.white); 
            botonsDemostracio[i].addActionListener(accioBoto); 
            panellBotons.add(botonsDemostracio[i]); 
        } 
        meuCont.add(panellBotons, BorderLayout.NORTH);

        missatgeFons = new JTextArea("Demostracions actives");
        meuCont.add(missatgeFons, BorderLayout.SOUTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800,400);
        this.setVisible(true);
    }

    public static void main(String[] args) throws Exception {
        new InterficieDemostracions(null);
    }
}
