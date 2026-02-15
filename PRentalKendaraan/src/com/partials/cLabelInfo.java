package com.partials;

import javax.swing.JLabel;

public class cLabelInfo extends JLabel{

    public cLabelInfo(String text, int x, int y, int width){

        super();
        setText(text);
        setBounds(x, y, width, 36);
        setVerticalAlignment(JLabel.CENTER);
        setFont(cFonts.LABEL_INFO_FONT);
        setForeground(cColor.HITAM);

    }

}
