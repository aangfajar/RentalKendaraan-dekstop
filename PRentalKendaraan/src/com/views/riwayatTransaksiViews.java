package com.views;

import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.program.controller;
import com.program.model;
import com.tamplates.cBerandaFrame;
import com.partials.*;

public class riwayatTransaksiViews extends cBerandaFrame{

    Integer idAdmin = null;

    private ImageIcon imageBeranda                   = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
    private JLabel labelImageBeranda                 = new JLabel(imageBeranda);

        //komponen sidebar menu
        private cSidebarMenu menuBeranda             = new cSidebarMenu("Beranda", 89);
        private cSidebarMenu menuDaftarKendaraan     = new cSidebarMenu("Daftar Kendaraan", 139);
        private cSidebarMenu menuDaftarPelanggan     = new cSidebarMenu("Daftar Pelanggan", 189);
        private cSidebarMenu menuRiwayatTransaksi    = new cSidebarMenu("Riwayat Transkasi", 239);
        private cSidebarMenu menuLogout              = new cSidebarMenu("Logout", 289);

        //komponen riwayat transaksi
        private cScrollPane spRiwayatTransaksi;
        private cTable tblRiwayatTransaksi;
        private cTextField pencarianRiwayatTransaksi = new cTextField(473, 19, 467, false);
        private cRadioButton rd1RiwayatTransaksi     = new cRadioButton("Semua", "semua", 23, 1, 100);
        private cRadioButton rd2RiwayatTransaksi     = new cRadioButton("On road", "onRoad", 142, 1, 112);
        private cRadioButton rd3RiwayatTransaksi     = new cRadioButton("Selesai", "selesai", 266, 1, 110);
        private cRadioButton rd4RiwayatTransaksi     = new cRadioButton("Belum Bayar", "belumBayar", 376, 1, 170);

        public riwayatTransaksiViews(Integer id){

            super("Beranda Admin");
            idAdmin = id;
            roleText.setText("Admin | "+model.getNamaAdmin(id));

            pencarianRiwayatTransaksi.setText("");
            menuRiwayatTransaksi.setBackground(cColor.TOSKA);
            menuRiwayatTransaksi.setForeground(cColor.PUTIH);
            menuRiwayatTransaksi.setSidebarAktif();
            menuText.setText("Riwayat Transaksi");
            tblRiwayatTransaksi = new cTable(model.getAllRiwayatTransaksi());
            tblRiwayatTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
            tblRiwayatTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
            tblRiwayatTransaksi.getColumnModel().getColumn(0).setWidth(0);
            spRiwayatTransaksi = new cScrollPane(tblRiwayatTransaksi, 23, 35, 856, 321);
            labelImageBeranda.setBounds(34, -16, 231, 121);

            ButtonGroup groupRdRiwayatTransaksi = new ButtonGroup();
            groupRdRiwayatTransaksi.add(rd1RiwayatTransaksi);
            groupRdRiwayatTransaksi.add(rd2RiwayatTransaksi);
            groupRdRiwayatTransaksi.add(rd3RiwayatTransaksi);
            groupRdRiwayatTransaksi.add(rd4RiwayatTransaksi);
            rd1RiwayatTransaksi.setSelected(true);

            rd1RiwayatTransaksi.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent me){
                    filterSearchRiwayatTransaksi.filter = "semua";
                    tblRiwayatTransaksi.setModel(filterSearchRiwayatTransaksi.search());
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setWidth(0);
                }
            });
            rd2RiwayatTransaksi.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent me){
                    filterSearchRiwayatTransaksi.filter = "on road";
                    tblRiwayatTransaksi.setModel(filterSearchRiwayatTransaksi.search());
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setWidth(0);
                }
            });
            rd3RiwayatTransaksi.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent me){
                    filterSearchRiwayatTransaksi.filter = "selesai";
                    tblRiwayatTransaksi.setModel(filterSearchRiwayatTransaksi.search());
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setWidth(0);
                }
            });
            rd4RiwayatTransaksi.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent me){
                    filterSearchRiwayatTransaksi.filter = "belum bayar";
                    tblRiwayatTransaksi.setModel(filterSearchRiwayatTransaksi.search());
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setWidth(0);
                }
            });

            pencarianRiwayatTransaksi.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent ae){
                    filterSearchRiwayatTransaksi.keyword = pencarianRiwayatTransaksi.getText();
                    tblRiwayatTransaksi.setModel(filterSearchRiwayatTransaksi.search());
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
                    tblRiwayatTransaksi.getColumnModel().getColumn(0).setWidth(0);
                }
            });

            menuBeranda.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseClicked(MouseEvent me){
                    controller.showBerandaAdmin(idAdmin);
                    riwayatTransaksiViews.this.setVisible(false);
                }
            });
            menuDaftarKendaraan.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseClicked(MouseEvent me){
                    controller.showDaftarKendaraanAdmin(idAdmin);
                    riwayatTransaksiViews.this.setVisible(false);
                }
            });
            menuDaftarPelanggan.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseClicked(MouseEvent me){
                    controller.showDaftarPelanggan(idAdmin);
                    riwayatTransaksiViews.this.setVisible(false);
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

            mainBeranda.add(pencarianRiwayatTransaksi);
            contentBeranda.add(rd1RiwayatTransaksi);
            contentBeranda.add(rd2RiwayatTransaksi);
            contentBeranda.add(rd3RiwayatTransaksi);
            contentBeranda.add(rd4RiwayatTransaksi);
            contentBeranda.add(spRiwayatTransaksi);
            sideBar.add(labelImageBeranda);
            sideBar.add(menuBeranda);
            sideBar.add(menuDaftarKendaraan);
            sideBar.add(menuDaftarPelanggan);
            sideBar.add(menuRiwayatTransaksi);
            sideBar.add(menuLogout);

        }

}
