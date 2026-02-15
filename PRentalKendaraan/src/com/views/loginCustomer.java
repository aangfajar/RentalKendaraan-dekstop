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

public class loginCustomer extends cStartFrame{

    //komponen untuk login customer
    private cFormLabel labelEmailLoginCustomer      = new cFormLabel("Email", 0, 83, 500, true);
    private cTextField txtEmailLoginCustomer        = new cTextField(50, 122, 400, true);
    private cErorLabel erorEmailLoginCustomer       = new cErorLabel("Email tidak boleh kosong!", 0, 167, 500, true);
    private cFormLabel labelPasswordLoginCustomer   = new cFormLabel("Password", 0, 201, 500, true);
    private cPasswordField txtPasswordLoginCustomer = new cPasswordField(50, 240, 400, true);
    private cErorLabel erorPasswordLoginCustomer    = new cErorLabel("Password tidak boleh kosong!", 0, 285, 500, true);
    private cToskaButton btnLoginCustomer           = new cToskaButton("Login", 50, 346, 400);
    private cLinkStart toRegisterCustomer           = new cLinkStart("Belum punya akun customer?", 131, 401, 240);
    private cLinkStart toLoginAdmin                 = new cLinkStart("Login Admin", 201, 424, 100);

        //konstruktor
    public loginCustomer(){
        super();
        setTitle("Login Customer");
        titleStart.setText("Login Customer");

        //validasi eror
        btnLoginCustomer.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent ae){

                String email = txtEmailLoginCustomer.getText();
                String password = String.valueOf(txtPasswordLoginCustomer.getPassword());

                if (email.equalsIgnoreCase("")||
                    password.equalsIgnoreCase("")) {
                    loginCustomer.this.setVisible(false);
                    if (email.equalsIgnoreCase("")) {
                        cardStart.add(erorEmailLoginCustomer);
                    }else{
                        cardStart.remove(erorEmailLoginCustomer);
                    }
                    if (password.equalsIgnoreCase("")) {
                        cardStart.add(erorPasswordLoginCustomer);
                    }else{
                        cardStart.remove(erorPasswordLoginCustomer);
                    }
                    loginCustomer.this.setVisible(true);
                }else{
                    if (model.verifyAkunCustomerTerdaftar(email, password)) {
                        controller.showDaftarKendaraanCustomer(model.getIdCustomer(email, password));
                        loginCustomer.this.setVisible(false);
                    }else{
                        JOptionPane.showMessageDialog(loginCustomer.this, "Silahkan periksa email dan password!!", "Gagal Login", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        //untuk link login customer ke register customer
        toRegisterCustomer.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showRegisterCustomer();
                loginCustomer.this.setVisible(false);
            }
        });
        //untuk link login customer ke login admin
        toLoginAdmin.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showLoginAdmin();
                loginCustomer.this.setVisible(false);
            }
        });

        cardStart.add(labelEmailLoginCustomer);
        cardStart.add(txtEmailLoginCustomer);
        cardStart.add(labelPasswordLoginCustomer);
        cardStart.add(txtPasswordLoginCustomer);
        cardStart.add(btnLoginCustomer);
        cardStart.add(toRegisterCustomer);
        cardStart.add(toLoginAdmin);
    }

}
