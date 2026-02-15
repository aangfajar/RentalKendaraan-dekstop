package com.views;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JOptionPane;

import com.tamplates.cRegisterFrame;
import com.partials.*;
import com.program.controller;
import com.program.model;

public class registerViews extends cRegisterFrame{

    //komponen frame register
    private cFormLabel labelNamaDaftarCustomer       = new cFormLabel("Nama", 0, 80, 500, true);
    private cTextField txtNamaDaftarCustomer         = new cTextField(50, 116, 400, true);
    private cErorLabel erorNamaDaftarCustomer        = new cErorLabel("Nama tidak boleh kosong!", 0, 161, 500, true);
    private cFormLabel labelEmailDaftarCustomer      = new cFormLabel("Email", 0, 192, 500, true);
    private cTextField txtEmailDaftarCustomer        = new cTextField(50, 228, 400, true);
    private cErorLabel erorEmailDaftarCustomer       = new cErorLabel("Email tidak boleh kosong!", 0, 273, 500, true);
    private cFormLabel labelNotelpDaftarCustomer     = new cFormLabel("Nomor Telp", 0, 304, 500, true);
    private cTextField txtNotelpDaftarCustomer       = new cTextField(50, 340, 400, true);
    private cErorLabel erorNotelpDaftarCustomer      = new cErorLabel("No.Telp tidak boleh kosong!", 0, 385, 500, true);
    private cFormLabel labelPasswordDaftarCustomer   = new cFormLabel("Password", 0, 416, 500, true);
    private cPasswordField txtPasswordDaftarCustomer = new cPasswordField(50, 452, 400, true);
    private cErorLabel erorPasswordDaftarCustomer    = new cErorLabel("Password tidak boleh kosong!", 0, 497, 500, true);
    private cToskaButton btnDaftarCustomer           = new cToskaButton("Daftar", 50, 540, 400);
    private cLinkStart toLoginCustomer               = new cLinkStart("Sudah punya akun customer?", 190, 9, 240);
    private cLinkStart toLoginAdmin                  = new cLinkStart("Login Admin", 260, 32, 100);

    //konstruktor
    public registerViews(){
        super("Registrasi Customer");
        titleRegistrasi.setText("Daftar Customer");

        txtNamaDaftarCustomer.setText("");
        txtEmailDaftarCustomer.setText("");
        txtNotelpDaftarCustomer.setText("");
        txtPasswordDaftarCustomer.setText("");

        //validasi eror
        btnDaftarCustomer.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent ae){

                String nama = txtNamaDaftarCustomer.getText();
                String email = txtEmailDaftarCustomer.getText();
                String noTelp = txtNotelpDaftarCustomer.getText();
                String password = String.valueOf(txtPasswordDaftarCustomer.getPassword());
                
                if (nama.equalsIgnoreCase("")||
                    email.equalsIgnoreCase("")||
                    noTelp.equalsIgnoreCase("")||
                    password.equalsIgnoreCase("")){
                    registerViews.this.setVisible(false);
                    if (nama.equalsIgnoreCase("")) {
                        cardRegister.add(erorNamaDaftarCustomer);
                    }else{
                        cardRegister.remove(erorNamaDaftarCustomer);
                    }
                    if (email.equalsIgnoreCase("")) {
                        cardRegister.add(erorEmailDaftarCustomer);
                    }else{
                        cardRegister.remove(erorEmailDaftarCustomer);
                    }
                    if (noTelp.equalsIgnoreCase("")) {
                        cardRegister.add(erorNotelpDaftarCustomer);
                    }else{
                        cardRegister.remove(erorNotelpDaftarCustomer);
                    }
                    if (password.equalsIgnoreCase("")) {
                        cardRegister.add(erorPasswordDaftarCustomer);
                    }else{
                        cardRegister.remove(erorPasswordDaftarCustomer);
                    }
                    registerViews.this.setVisible(true);
                }else{
                    if (model.verifyAkunCustomerNotTerdaftar(email, password)) {
                        controller.showLoginCustomer();
                        registerViews.this.setVisible(false);
                        model.registerCustomer(nama, email, noTelp, password);
                        JOptionPane.showMessageDialog(registerViews.this, "Daftar Berhasil!!", "Berhasil Daftar", JOptionPane.INFORMATION_MESSAGE);
                    }else{
                        JOptionPane.showMessageDialog(registerViews.this, "Email dan Password sudah terdaftar!!", "Gagal Daftar", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        toLoginCustomer.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showLoginCustomer();
                registerViews.this.setVisible(false);
            }
        });
        toLoginAdmin.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showLoginAdmin();
                registerViews.this.setVisible(false);
            }
        });

        cardRegister.add(labelNamaDaftarCustomer);
        cardRegister.add(txtNamaDaftarCustomer);
        cardRegister.add(labelEmailDaftarCustomer);
        cardRegister.add(txtEmailDaftarCustomer);
        cardRegister.add(labelNotelpDaftarCustomer);
        cardRegister.add(txtNotelpDaftarCustomer);
        cardRegister.add(labelPasswordDaftarCustomer);
        cardRegister.add(txtPasswordDaftarCustomer);
        cardRegister.add(btnDaftarCustomer);
        cardLink.add(toLoginCustomer);
        cardLink.add(toLoginAdmin);
    }
}
