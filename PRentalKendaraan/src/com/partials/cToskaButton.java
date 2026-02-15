package com.partials;

import javax.swing.JButton;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class cToskaButton extends JButton{

    public cToskaButton(String text, int x, int y, int width){
        super();
        setText(text);
        setBounds(x, y, width,45);
        setFont(cFonts.BUTTON_FONT);
        setBackground(cColor.TOSKA);
        setForeground(cColor.PUTIH);
        setBorder(null);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e){
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(MouseEvent e){
                setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
    }

}
