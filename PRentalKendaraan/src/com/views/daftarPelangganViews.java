package com.views;

import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.program.controller;
import com.program.model;
import com.tamplates.cBerandaFrame;
import com.partials.*;

public class daftarPelangganViews extends cBerandaFrame{

    Integer idAdmin = null;

    private ImageIcon imageBeranda              = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
    private JLabel labelImageBeranda            = new JLabel(imageBeranda);

    //komponen sidebar menu
    private cSidebarMenu menuBeranda            = new cSidebarMenu("Beranda", 89);
    private cSidebarMenu menuDaftarKendaraan    = new cSidebarMenu("Daftar Kendaraan", 139);
    private cSidebarMenu menuDaftarPelanggan    = new cSidebarMenu("Daftar Pelanggan", 189);
    private cSidebarMenu menuRiwayatTransaksi   = new cSidebarMenu("Riwayat Transkasi", 239);
    private cSidebarMenu menuLogout             = new cSidebarMenu("Logout", 289);

    //komponen daftar pelanggan
    private cScrollPane spDaftarPelanggan;
    private cTable tblDaftarPelanggan;
    private cTextField pencarianDaftarPelanggan = new cTextField(473, 19, 467, false);

    public daftarPelangganViews(Integer id){

        super("Beranda Admin");
        idAdmin = id;
        roleText.setText("Admin | "+model.getNamaAdmin(id));

        pencarianDaftarPelanggan.setText("");
        menuDaftarPelanggan.setBackground(cColor.TOSKA);
        menuDaftarPelanggan.setForeground(cColor.PUTIH);
        menuDaftarPelanggan.setSidebarAktif();
        menuText.setText("Daftar Pelanggan");
        tblDaftarPelanggan = new cTable(model.getAllDaftarPelanggan());
        tblDaftarPelanggan.getColumnModel().getColumn(0).setMinWidth(0);
        tblDaftarPelanggan.getColumnModel().getColumn(0).setMaxWidth(0);
        tblDaftarPelanggan.getColumnModel().getColumn(0).setWidth(0);
        spDaftarPelanggan = new cScrollPane(tblDaftarPelanggan, 23, 35, 856, 321);
        labelImageBeranda.setBounds(34, -16, 231, 121);

        pencarianDaftarPelanggan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae){
                String keyword = pencarianDaftarPelanggan.getText();
                tblDaftarPelanggan.setModel(model.getSearchAllDaftarPelanggan(keyword));
                tblDaftarPelanggan.getColumnModel().getColumn(0).setMinWidth(0);
                tblDaftarPelanggan.getColumnModel().getColumn(0).setMaxWidth(0);
                tblDaftarPelanggan.getColumnModel().getColumn(0).setWidth(0);
            }
        });

        menuBeranda.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showBerandaAdmin(idAdmin);
                daftarPelangganViews.this.setVisible(false);
            }
        });
        menuDaftarKendaraan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanAdmin(idAdmin);
                daftarPelangganViews.this.setVisible(false);
            }
        });
        menuRiwayatTransaksi.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showRiwayatTransaksi(idAdmin);
                daftarPelangganViews.this.setVisible(false);
            }
        });
        menuLogout.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(java.awt.event.MouseEvent me){
                Object[] options = { "KELUAR", "BATAL" };
                int confirm = JOptionPane.showOptionDialog(null, "Yakin dek mau keluar?", "Logout",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, options, options[0]);
                if(confirm == 0 ){
                    idAdmin = null;
                    setVisible(false);
                    controller.showLoginAdmin();
                }
            }
        });

        mainBeranda.add(pencarianDaftarPelanggan);
        contentBeranda.add(spDaftarPelanggan);
        sideBar.add(labelImageBeranda);
        sideBar.add(menuBeranda);
        sideBar.add(menuDaftarKendaraan);
        sideBar.add(menuDaftarPelanggan);
        sideBar.add(menuRiwayatTransaksi);
        sideBar.add(menuLogout);

    }

}
