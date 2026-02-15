package com.partials;

import javax.swing.JRadioButton;

public class cRadioButton extends JRadioButton{

    public cRadioButton(String text, String value, int x, int y, int width){

        super();
        setBounds(x, y, width, 30);
        setFont(cFonts.RADIOBUTTON_FONT);
        setForeground(cColor.MERAH);
        setBackground(cColor.TOSKAMUDA);
        setVerticalAlignment(JRadioButton.CENTER);
        setActionCommand(value);
        setText(text);

    }

}
