package com.tamplates;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.partials.cColor;
import com.partials.cFonts;
import com.partials.cTombolKeluar;

public abstract class cBerandaFrame extends JFrame{

    //objek
    public JPanel mainBeranda         = new JPanel();
    public JPanel header              = new JPanel();
    public JPanel sideBar             = new JPanel();
    public JPanel contentBeranda      = new JPanel();
    public cTombolKeluar tombolKeluar = new cTombolKeluar(880);
    public JLabel roleText            = new JLabel("Role | Nama role");
    public JLabel menuText            = new JLabel("Menu Title");

    //kontruktor
    public cBerandaFrame(){
        super();
        setSize(1280, 720);
        setLocationRelativeTo(null);
        setLayout(null);
        setUndecorated(true);
        setDefaultCloseOperation(cRegisterFrame.EXIT_ON_CLOSE);
        
        header.setBackground(cColor.TOSKA);
        header.setBounds(300,0,980,89);
        header.setLayout(null);

        mainBeranda.setBackground(cColor.TOSKATUA);
        mainBeranda.setBounds(300,89,980,631);
        mainBeranda.setLayout(null);
        
        sideBar.setBackground(cColor.TOSKAMUDA);
        sideBar.setBounds(0,0,300,720);
        sideBar.setLayout(null);
        
        contentBeranda.setBackground(cColor.TOSKAMUDA);
        contentBeranda.setBounds(40,83,900,480);
        contentBeranda.setLayout(null);

        roleText.setFont(cFonts.ROLE_TEXT_FONT);
        roleText.setForeground(cColor.PUTIH);
        roleText.setBounds(34, 26, 1000, 36);
        roleText.setVerticalAlignment(JLabel.CENTER);
        
        menuText.setFont(cFonts.MENU_TITLE_FONT);
        menuText.setForeground(cColor.HITAM);
        menuText.setBounds(40, 9, 500, 60);
        menuText.setVerticalAlignment(JLabel.CENTER);

        //final
        header.add(tombolKeluar);
        header.add(roleText);

        mainBeranda.add(contentBeranda);
        mainBeranda.add(menuText);
        add(mainBeranda);
        add(sideBar);
        add(header);
        
    }

    //kontruktor parameter
    public cBerandaFrame(String title){
        this();
        setTitle(title);
    }

}
