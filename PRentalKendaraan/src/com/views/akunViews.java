package com.views;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.program.controller;
import com.program.model;
import com.tamplates.cBerandaFrame;
import com.partials.*;

public class akunViews extends cBerandaFrame{

        Integer idCustomer = null;

        private ImageIcon imageBeranda           = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
        private JLabel labelImageBeranda         = new JLabel(imageBeranda);

        //komponen sidebar menu
        private cSidebarMenu menuDaftarKendaraan = new cSidebarMenu("Daftar Kendaraan", 89);
        private cSidebarMenu menuPesananAnda     = new cSidebarMenu("Pesanan Anda", 139);
        private cSidebarMenu menuRiwayatPesanan  = new cSidebarMenu("Riwayat Pesanan", 189);
        private cSidebarMenu menuAkun            = new cSidebarMenu("Akun", 239);
        private cSidebarMenu menuLogout          = new cSidebarMenu("Logout", 289);

        //komponen akun
        private cLabelDataAkun labelDataAkunAkun = new cLabelDataAkun("Data Akun Saya", 22, 14);
        private cFormLabel labelNamaAkun         = new cFormLabel("Nama", 22, 68, 400, false);
        private cTextField txtNamaAkun           = new cTextField(22, 104, 400, false);
        private cErorLabel erorNamaAkun          = new cErorLabel("Nama tidak boleh kosong!", 22, 149, 400, false);
        private cFormLabel labelNoTelpAkun       = new cFormLabel("No.Telp", 22, 178, 400, false);
        private cTextField txtNoTelpAkun         = new cTextField(22, 214, 400, false);
        private cErorLabel erorNoTelpAkun        = new cErorLabel("No.Telp tidak boleh kosong!", 22, 259, 400, false);
        private cFormLabel labelEmailAkun        = new cFormLabel("Email", 22, 288, 400, false);
        private cTextField txtEmailAkun          = new cTextField(22, 324, 400, false);
        private cErorLabel erorEmailAkun         = new cErorLabel("Email tidak boleh kosong!", 22, 369, 400, false);
        private cToskaButton btnUbahDataAkun     = new cToskaButton("Ubah Data Akun", 22, 410, 250);
        private ImageIcon imageAkun              = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\gorent ngadek.png").getImage().getScaledInstance(480, 480, Image.SCALE_SMOOTH));
        private JLabel labelImageAkun            = new JLabel(imageAkun);


        public akunViews(Integer id){

        super("Beranda Customer");
        idCustomer = id;
        roleText.setText("Customer | "+ model.getNamaCustomer(id));

        menuAkun.setBackground(cColor.TOSKA);
        menuAkun.setForeground(cColor.PUTIH);
        menuAkun.setSidebarAktif();
        menuText.setText("Akun");
        labelImageAkun.setBounds(774, 0, 126, 480);
        labelImageBeranda.setBounds(34, -16, 231, 121);

        txtNamaAkun.setText(model.getNamaCustomer(idCustomer));
        txtNoTelpAkun.setText(model.getNoTelp(idCustomer));
        txtEmailAkun.setText(model.getEmail(idCustomer));

        //validasi eror
        btnUbahDataAkun.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent ae){

                String nama = txtNamaAkun.getText();
                String noTelp = txtNoTelpAkun.getText();
                String email = txtEmailAkun.getText();

                if (nama.equalsIgnoreCase("")||
                    noTelp.equalsIgnoreCase("")||
                    email.equalsIgnoreCase("")){
                    akunViews.this.setVisible(false);
                    if (nama.equalsIgnoreCase("")) {
                        contentBeranda.add(erorNamaAkun);
                    }else{
                        contentBeranda.remove(erorNamaAkun);
                    }
                    if (noTelp.equalsIgnoreCase("")) {
                        contentBeranda.add(erorNoTelpAkun);
                    }else{
                        contentBeranda.remove(erorNoTelpAkun);
                    }
                    if (email.equalsIgnoreCase("")) {
                        contentBeranda.add(erorEmailAkun);
                    }else{
                        contentBeranda.remove(erorEmailAkun);
                    }
                    akunViews.this.setVisible(true);
                }else{
                    model.updateDataCustomer(idCustomer, nama, email, noTelp);
                }if (model.updateDataCustomer(idCustomer, nama, email, noTelp) == true) {
                    JOptionPane.showMessageDialog(null, "Data berhasil di ubah!", "Yeaaayyy", JOptionPane.INFORMATION_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(null, "Email sudah terdaftar!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        menuDaftarKendaraan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanCustomer(idCustomer);
                akunViews.this.setVisible(false);
            }
        });
        menuPesananAnda.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showPesananAnda(idCustomer);
                akunViews.this.setVisible(false);
            }
        });
        menuRiwayatPesanan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showRiwayatPesanan(idCustomer);
                akunViews.this.setVisible(false);
            }
        });
        menuLogout.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(java.awt.event.MouseEvent me){
                Object[] options = { "KELUAR", "BATAL" };
                int confirm = JOptionPane.showOptionDialog(null, "Yakin dek mau keluar?", "Logout",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, options, options[0]);
                if(confirm == 0 ){
                    idCustomer = null;
                    controller.showLoginCustomer();
                    akunViews.this.setVisible(false);
                }
            }
        });
        sideBar.add(menuDaftarKendaraan);
        sideBar.add(menuPesananAnda);
        sideBar.add(menuRiwayatPesanan);
        sideBar.add(menuAkun);
        sideBar.add(menuLogout);
        sideBar.add(labelImageBeranda);
        contentBeranda.add(labelDataAkunAkun);
        contentBeranda.add(labelNamaAkun);
        contentBeranda.add(txtNamaAkun);
        contentBeranda.add(labelNoTelpAkun);
        contentBeranda.add(txtNoTelpAkun);
        contentBeranda.add(labelEmailAkun);
        contentBeranda.add(txtEmailAkun);
        contentBeranda.add(btnUbahDataAkun);
        contentBeranda.add(labelImageAkun);
        setVisible(true);

        }

}
