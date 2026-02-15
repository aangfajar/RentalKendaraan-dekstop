package com.partials;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.border.LineBorder;

public class cDatePicker extends JDateChooser{

    public cDatePicker(int x, int y, int width) {
        super();  // Memanggil konstruktor superclass
        setBounds(x, y, width, 45);
        setFont(cFonts.TEXT_FIELD_FONT);
        setBorder(new LineBorder(cColor.TOSKA, 2));
        setForeground(cColor.HITAM);
        setDateFormatString("dd/MM/yyyy"); // Menentukan format tanggal
        setBackground(Color.LIGHT_GRAY); // Mengatur warna latar belakang
    }

    // Menambahkan validasi untuk memastikan tanggal yang dipilih setelah hari ini
    @Override
    public void setDate(Date date) {
        if (date != null && date.before(new Date())) {
            JOptionPane.showMessageDialog(this, "Tanggal tidak boleh sebelum hari ini!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else {
            super.setDate(date);  // Memanggil setDate dari superclass jika valid
        }
    }

    // Menambahkan metode custom untuk mendapatkan tanggal dalam format tertentu
    public String getFormattedDate() {
        Date selectedDate = getDate();
        if (selectedDate != null) {
            return String.format("%1$td/%1$tm/%1$tY", selectedDate); // Format tanggal dd/MM/yyyy
        } else {
            return "Tanggal belum dipilih";
        }
    }

}
