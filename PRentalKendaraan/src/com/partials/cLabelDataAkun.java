package com.partials;

import javax.swing.JLabel;

public class cLabelDataAkun extends JLabel{

    public cLabelDataAkun(String text, int x, int y){

        super();
        setText(text);
        setBounds(x, y, 258, 48);
        setVerticalAlignment(JLabel.CENTER);
        setFont(cFonts.LABEL_INFO_FONT);
        setForeground(cColor.HITAM);

    }

}
