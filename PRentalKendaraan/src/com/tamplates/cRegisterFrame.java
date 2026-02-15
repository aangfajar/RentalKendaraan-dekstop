package com.tamplates;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.partials.cColor;
import com.partials.cFonts;
import com.partials.cTombolKeluar;

public abstract class cRegisterFrame extends JFrame {

    //objek
    private ImageIcon imageRegistrasi = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo gorent.png").getImage().getScaledInstance(600, 600, Image.SCALE_SMOOTH));
    private JLabel labelImage         = new JLabel(imageRegistrasi);
    public JPanel bg                  = new JPanel();
    public JPanel cardRegister        = new JPanel();
    public JPanel headerCardRegister  = new JPanel();
    public JPanel cardLink            = new JPanel();
    public JLabel titleRegistrasi     = new JLabel("Tittle Registrasi");
    public cTombolKeluar tombolKeluar = new cTombolKeluar(1180);

    //konstruktor
    public cRegisterFrame(){
        super();
        setSize(1280, 720);
        setLocationRelativeTo(null);
        setLayout(null);
        setUndecorated(true);
        setDefaultCloseOperation(cRegisterFrame.EXIT_ON_CLOSE);

        labelImage.setBounds(612, 81, 620, 418);

        bg.setBackground(cColor.TOSKA);
        bg.setBounds(0,0,1280,720);
        bg.setLayout(null);

        cardRegister.setBackground(cColor.TOSKAMUDA);
        cardRegister.setBounds(65, 51, 500, 619);
        cardRegister.setLayout(null);

        headerCardRegister.setBackground(cColor.TOSKATUA);
        headerCardRegister.setBounds(65, 50, 500, 86);
        headerCardRegister.setLayout(null);

        cardLink.setBackground(cColor.TOSKATUA);
        cardLink.setBounds(612, 498, 620, 65);
        cardLink.setLayout(null);

        titleRegistrasi.setFont(cFonts.JUDUL_LOGIN_REGISTRASI);
        titleRegistrasi.setForeground(cColor.HITAM);
        titleRegistrasi.setBounds(0, 13, 500, 60);
        titleRegistrasi.setHorizontalAlignment(JLabel.CENTER);
        titleRegistrasi.setVerticalAlignment(JLabel.CENTER);

        headerCardRegister.add(titleRegistrasi);
        bg.add(labelImage);
        bg.add(headerCardRegister);
        bg.add(cardRegister);
        bg.add(cardLink);
        bg.add(tombolKeluar);
        add(bg);
        
    }

    //kontruktor parameter
    public cRegisterFrame(String title){
        this();
        setTitle(title);
    }

}
