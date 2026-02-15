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

public class berandaAdminViews extends cBerandaFrame{

    Integer idAdmin = null;

    private ImageIcon imageBeranda            = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
    private JLabel labelImageBeranda          = new JLabel(imageBeranda);

    //komponen sidebar menu
    private cSidebarMenu menuBeranda          = new cSidebarMenu("Beranda", 89);
    private cSidebarMenu menuDaftarKendaraan  = new cSidebarMenu("Daftar Kendaraan", 139);
    private cSidebarMenu menuDaftarPelanggan  = new cSidebarMenu("Daftar Pelanggan", 189);
    private cSidebarMenu menuRiwayatTransaksi = new cSidebarMenu("Riwayat Transkasi", 239);
    private cSidebarMenu menuLogout           = new cSidebarMenu("Logout", 289);

    //komponen beranda
    private ImageIcon imageMenuBeranda        = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo gorent.png").getImage().getScaledInstance(424, 424, Image.SCALE_SMOOTH));
    private JLabel labelImageMenuBeranda      = new JLabel(imageMenuBeranda);
    private cLabelInfo labelInfo1             = new cLabelInfo("Kendaraan Tersedia", 41, 25, 250);
    private cLabelInfo labelInfo2             = new cLabelInfo("Kendaraan Tersewa", 461, 25, 250);
    private cLabelInfo labelInfo3             = new cLabelInfo("Penyewaan Aktif", 41, 222, 250);
    private cBigFont valueLabelInfo1          = new cBigFont("0", 41, 51, 400);
    private cBigFont valueLabelInfo2          = new cBigFont("0", 461, 51, 400);
    private cBigFont valueLabelInfo3          = new cBigFont("0", 41, 248, 400);

    public berandaAdminViews(Integer id){
        super("Beranda Admin");
        idAdmin = id;
        roleText.setText("Admin | "+model.getNamaAdmin(id));

        menuBeranda.setBackground(cColor.TOSKA);
        menuBeranda.setForeground(cColor.PUTIH);
        menuBeranda.setSidebarAktif();
        menuText.setText("Beranda");
        labelImageMenuBeranda.setBounds(450, 143, 424, 306);
        labelImageBeranda.setBounds(34, -16, 231, 121);
        valueLabelInfo1.setText(String.valueOf(model.getAllKendaraanTersedia()));
        valueLabelInfo2.setText(String.valueOf(model.getAllKendaraanTersewa()));
        valueLabelInfo3.setText(String.valueOf(model.getAllCustomerOnRoad()));

        menuDaftarKendaraan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanAdmin(idAdmin);
                berandaAdminViews.this.setVisible(false);
            }
        });
        menuDaftarPelanggan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarPelanggan(idAdmin);
                berandaAdminViews.this.setVisible(false);
            }
        });
        menuRiwayatTransaksi.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showRiwayatTransaksi(idAdmin);
                berandaAdminViews.this.setVisible(false);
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

        sideBar.add(labelImageBeranda);
        contentBeranda.add(labelImageMenuBeranda);
        contentBeranda.add(labelInfo1);
        contentBeranda.add(labelInfo2);
        contentBeranda.add(labelInfo3);
        contentBeranda.add(valueLabelInfo1);
        contentBeranda.add(valueLabelInfo2);
        contentBeranda.add(valueLabelInfo3);
        sideBar.add(menuBeranda);
        sideBar.add(menuDaftarKendaraan);
        sideBar.add(menuDaftarPelanggan);
        sideBar.add(menuRiwayatTransaksi);
        sideBar.add(menuLogout);
    }

}
