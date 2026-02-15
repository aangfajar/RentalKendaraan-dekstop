package com.partials;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JComboBox;
import javax.swing.border.LineBorder;

public class cComboBox extends JComboBox{

    public cComboBox(String[] item, int x, int y){

        super(item);
        setBounds(x, y, 200, 45);
        setBackground(cColor.PUTIH);
        setForeground(cColor.HITAM);
        setFont(cFonts.TEXT_FIELD_FONT);
        setBorder(new LineBorder(cColor.TOSKA, 2));
        addMouseListener(new MouseAdapter(){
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
