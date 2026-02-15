package com.partials;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class cTombolKeluar extends JLabel{

    public cTombolKeluar(int x){
        super();
        setBounds(x, 9, 80, 36);
        setText("Keluar");
        setFont(cFonts.EXIT_FONT);
        setForeground(cColor.HITAM);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e){
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(MouseEvent e){
                setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
            public void mouseClicked(MouseEvent e){
                Object[] options = { "KELUAR", "BATAL" };
                int Konfirmasi = JOptionPane.showOptionDialog(null, "Yakin dek mau keluar?", "Konfirmasi Keluar",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, options, options[0]);

                if (Konfirmasi == 0) {
                    System.exit(0);
                }
            }
        });
    }

}
