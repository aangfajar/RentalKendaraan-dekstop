package com.partials;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JLabel;

public class cSidebarMenu extends JLabel{

    public MouseAdapter sidebarAktif = new MouseAdapter(){
        @Override
            public void mouseEntered(MouseEvent e){
                setBackground(cColor.TOSKA);
                setForeground(cColor.PUTIH);
            }
            public void mouseExited(MouseEvent e){
                setBackground(cColor.TOSKA);
                setForeground(cColor.PUTIH);
            }
    };

    public MouseAdapter sidebarNonAktif = new MouseAdapter(){
        @Override
            public void mouseEntered(MouseEvent e){
                setBackground(cColor.TOSKA);
                setForeground(cColor.PUTIH);
            }
            public void mouseExited(MouseEvent e){
                setBackground(cColor.TOSKAMUDA);
                setForeground(cColor.ABUABU);
            }
    };

    public cSidebarMenu(String text, int y){

        super();
        setText("     "+text);
        setBounds(0, y, 300, 50);
        setOpaque(true);
        setFont(cFonts.FORM_LABEL_FONT);
        setForeground(cColor.ABUABU);
        setBackground(cColor.TOSKAMUDA);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e){
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(MouseEvent e){
                setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
        setSidebarNonAktif();
    }

    public void setSidebarAktif(){
        try {
            removeMouseListener(sidebarNonAktif);
            addMouseListener(sidebarAktif);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void setSidebarNonAktif(){
        try {
            removeMouseListener(sidebarAktif);
            addMouseListener(sidebarNonAktif);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
