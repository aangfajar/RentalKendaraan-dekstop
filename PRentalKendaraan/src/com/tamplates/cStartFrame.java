package com.tamplates;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.partials.cColor;
import com.partials.cFonts;
import com.partials.cTombolKeluar;

public abstract class cStartFrame extends JFrame{

    //objek
    private ImageIcon imageLogin      = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH));
    private JLabel labelImage         = new JLabel(imageLogin);
    public JPanel bg                  = new JPanel();
    public JPanel cardStart           = new JPanel();
    public JPanel headerCardStart     = new JPanel();
    public cTombolKeluar tombolKeluar = new cTombolKeluar(1180);
    public JLabel titleStart          = new JLabel("Title Start");

    //kontruktor
    public cStartFrame(){
        super();
        setSize(1280, 720);
        setLocationRelativeTo(null);
        setLayout(null);
        setUndecorated(true);
        setDefaultCloseOperation(cStartFrame.EXIT_ON_CLOSE);

        labelImage.setBounds(390, -148, 500, 500);

        bg.setBackground(cColor.TOSKA);
        bg.setBounds(0,0,1280,720);
        bg.setLayout(null);
        
        cardStart.setBackground(cColor.TOSKAMUDA);
        cardStart.setBounds(388, 196, 500, 480);
        cardStart.setLayout(null);
        
        headerCardStart.setBackground(cColor.TOSKATUA);
        headerCardStart.setBounds(388, 196, 500, 86);
        headerCardStart.setLayout(null);

        titleStart.setFont(cFonts.JUDUL_LOGIN_REGISTRASI);
        titleStart.setForeground(cColor.HITAM);
        titleStart.setBounds(1, 13, 500, 60);
        titleStart.setHorizontalAlignment(JLabel.CENTER);
        titleStart.setVerticalAlignment(JLabel.CENTER);
        
        headerCardStart.add(titleStart);
        bg.add(tombolKeluar);
        bg.add(labelImage);
        bg.add(headerCardStart);
        bg.add(cardStart);
        add(bg);

    }

    //kontruktor parameter
    public cStartFrame(String title){
        this();
        setTitle(title);
    }

}
