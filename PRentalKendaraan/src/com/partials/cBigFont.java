package com.partials;

import javax.swing.JLabel;

public class cBigFont extends JLabel{

    public cBigFont(String text, int x, int y, int width){

        super();
        setText(text);
        setBounds(x, y, width, 96);
        setVerticalAlignment(JLabel.CENTER);
        setFont(cFonts.BIG_FONT);
        setForeground(cColor.MERAH);

    }

}
