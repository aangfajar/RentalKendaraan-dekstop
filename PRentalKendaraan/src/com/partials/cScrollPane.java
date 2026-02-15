package com.partials;

import java.awt.Component;

import javax.swing.JScrollPane;
import javax.swing.border.LineBorder;

public class cScrollPane extends JScrollPane{

    public cScrollPane(Component view, int x, int y, int width, int height){

        super(view);
        setBounds(x, y, width, height);
        getViewport().setBackground(cColor.TOSKAMUDA);
        setBorder(new LineBorder(cColor.TOSKA,2));

    }

}
