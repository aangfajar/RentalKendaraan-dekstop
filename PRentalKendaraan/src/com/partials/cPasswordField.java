package com.partials;

import javax.swing.JPasswordField;
import javax.swing.border.LineBorder;

public class cPasswordField extends JPasswordField {

    public cPasswordField(int x, int y, int width, boolean centerAligtment){
        super();
        setBounds(x, y, width, 45);
        if (centerAligtment) {
            setHorizontalAlignment(JPasswordField.CENTER);
        }
        setFont(cFonts.TEXT_FIELD_FONT);
        setForeground(cColor.HITAM);
        setBorder(new LineBorder(cColor.TOSKA, 2));
    }

}
