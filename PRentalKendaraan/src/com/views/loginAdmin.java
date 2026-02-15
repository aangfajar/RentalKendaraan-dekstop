package com.views;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JOptionPane;

import com.tamplates.cStartFrame;
import com.partials.*;
import com.program.controller;
import com.program.model;

public class loginAdmin extends cStartFrame{

    //komponen untuk login admin
    private cFormLabel labelEmailLoginAdmin         = new cFormLabel("Email", 0, 83, 500, true);
    private cTextField txtEmailLoginAdmin           = new cTextField(50, 122, 400, true);
    private cErorLabel erorEmailLoginAdmin          = new cErorLabel("Email tidak boleh kosong!", 0, 167, 500, true);
    private cFormLabel labelPasswordLoginAdmin      = new cFormLabel("Password", 0, 201, 500, true);
    private cPasswordField txtPasswordLoginAdmin    = new cPasswordField(50, 240, 400, true);
    private cErorLabel erorPasswordLoginAdmin       = new cErorLabel("Password tidak boleh kosong!", 0, 285, 500, true);
    private cToskaButton btnLoginAdmin              = new cToskaButton("Login", 50, 346, 400);
    private cLinkStart toLoginCustomer              = new cLinkStart("Login Customer", 185, 401, 130);

    public loginAdmin(){
        super();
        setTitle("Login Admin");
        titleStart.setText("Login Admin");
        cardStart.add(labelEmailLoginAdmin);
        cardStart.add(txtEmailLoginAdmin);
        cardStart.add(labelPasswordLoginAdmin);
        cardStart.add(txtPasswordLoginAdmin);
        cardStart.add(btnLoginAdmin);
        cardStart.add(toLoginCustomer);
        btnLoginAdmin.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent ae){
                
                String email = txtEmailLoginAdmin.getText();
                String password = String.valueOf(txtPasswordLoginAdmin.getPassword());

                if (email.equalsIgnoreCase("")||
                    password.equalsIgnoreCase("")) {
                    loginAdmin.this.setVisible(false);
                    if (email.equalsIgnoreCase("")) {
                        cardStart.add(erorEmailLoginAdmin);
                    }else{
                        cardStart.remove(erorEmailLoginAdmin);
                    }
                    if (password.equalsIgnoreCase("")) {
                        cardStart.add(erorPasswordLoginAdmin);
                    }else{
                        cardStart.remove(erorPasswordLoginAdmin);
                    }
                    loginAdmin.this.setVisible(true);
                }else{
                    if (model.verifyAkunAdmin(email, password)) {
                        controller.showBerandaAdmin(model.getIdAdmin(email, password));
                        loginAdmin.this.setVisible(false);
                    }else{
                        JOptionPane.showMessageDialog(loginAdmin.this, "Silahkan periksa email dan password!!", "Gagal Login", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        toLoginCustomer.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showLoginCustomer();
                loginAdmin.this.setVisible(false);
            }
        });
    }

}
