package com.partials;

import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class cTextField extends JTextField {

    public cTextField(int x, int y, int width, boolean centerAligtment){
        super();
        setBounds(x, y, width, 45);
        if (centerAligtment) {
            setHorizontalAlignment(JTextField.CENTER);
        }
        setFont(cFonts.TEXT_FIELD_FONT);
        setForeground(cColor.HITAM);
        setBorder(new LineBorder(cColor.TOSKA, 2));
    }

}
