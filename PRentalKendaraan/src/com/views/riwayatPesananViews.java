package com.views;

import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.program.controller;
import com.program.model;
import com.tamplates.cBerandaFrame;
import com.partials.*;

public class riwayatPesananViews extends cBerandaFrame{

    Integer idCustomer = null;

    private ImageIcon imageBeranda           = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
    private JLabel labelImageBeranda         = new JLabel(imageBeranda);

    //komponen sidebar menu
    private cSidebarMenu menuDaftarKendaraan = new cSidebarMenu("Daftar Kendaraan", 89);
    private cSidebarMenu menuPesananAnda     = new cSidebarMenu("Pesanan Anda", 139);
    private cSidebarMenu menuRiwayatPesanan  = new cSidebarMenu("Riwayat Pesanan", 189);
    private cSidebarMenu menuAkun            = new cSidebarMenu("Akun", 239);
    private cSidebarMenu menuLogout          = new cSidebarMenu("Logout", 289);

    //komponen riwayat pesanan
    private cScrollPane spRiwayatPesanan;
    private cTable tblRiwayatPesanan;

    public riwayatPesananViews(Integer id){
        super("Beranda Customer");
        idCustomer = id;
        roleText.setText("Customer | "+ model.getNamaCustomer(id));

        menuRiwayatPesanan.setBackground(cColor.TOSKA);
        menuRiwayatPesanan.setForeground(cColor.PUTIH);
        menuRiwayatPesanan.setSidebarAktif();
        menuText.setText("Riwayat Pesanan");
        tblRiwayatPesanan = new cTable(model.getAllRiwayatPesanan(idCustomer));
        tblRiwayatPesanan.getColumnModel().getColumn(0).setMinWidth(0);
        tblRiwayatPesanan.getColumnModel().getColumn(0).setMaxWidth(0);
        tblRiwayatPesanan.getColumnModel().getColumn(0).setWidth(0);
        spRiwayatPesanan = new cScrollPane(tblRiwayatPesanan, 23, 35, 856, 321);
        labelImageBeranda.setBounds(34, -16, 231, 121);

        menuDaftarKendaraan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanCustomer(idCustomer);
                riwayatPesananViews.this.setVisible(false);
            }
        });
        menuPesananAnda.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showPesananAnda(idCustomer);
                riwayatPesananViews.this.setVisible(false);
            }
        });
        menuAkun.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showAkun(idCustomer);
                riwayatPesananViews.this.setVisible(false);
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
                    riwayatPesananViews.this.setVisible(false);
                }
            }
        });
        sideBar.add(menuDaftarKendaraan);
        sideBar.add(menuPesananAnda);
        sideBar.add(menuRiwayatPesanan);
        sideBar.add(menuAkun);
        sideBar.add(menuLogout);
        sideBar.add(labelImageBeranda);
        contentBeranda.add(spRiwayatPesanan);
        setVisible(true);
    }

}
