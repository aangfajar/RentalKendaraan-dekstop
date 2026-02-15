package com.views;

import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.program.controller;
import com.program.model;
import com.tamplates.cBerandaFrame;
import com.partials.*;
public class pesananAndaViews extends cBerandaFrame{

    Integer idCustomer = null;

    private ImageIcon imageBeranda           = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
    private JLabel labelImageBeranda         = new JLabel(imageBeranda);

    //komponen sidebar menu
    private cSidebarMenu menuDaftarKendaraan = new cSidebarMenu("Daftar Kendaraan", 89);
    private cSidebarMenu menuPesananAnda     = new cSidebarMenu("Pesanan Anda", 139);
    private cSidebarMenu menuRiwayatPesanan  = new cSidebarMenu("Riwayat Pesanan", 189);
    private cSidebarMenu menuAkun            = new cSidebarMenu("Akun", 239);
    private cSidebarMenu menuLogout          = new cSidebarMenu("Logout", 289);

    //komponen pesananAnda
    private cScrollPane spPesananAnda;
    private cTable tblPesananAnda;
    private cToskaButton btnKembalikan      = new cToskaButton("Kembalikan", 23, 403, 200);
    private cToskaButton btnBayar           = new cToskaButton("Bayar", 23, 403, 200);
    private cRedButton btnBatalkan          = new cRedButton("Batalkan", 246, 403, 200);
    private cRadioButton rd1PesananAnda     = new cRadioButton("Semua", "semua", 23, 1, 100);
    private cRadioButton rd2PesananAnda     = new cRadioButton("On road", "onRoad", 142, 1, 112);
    private cRadioButton rd3PesananAnda     = new cRadioButton("Selesai", "selesai", 266, 1, 110);
    private cRadioButton rd4PesananAnda     = new cRadioButton("Belum Bayar", "belumBayar", 376, 1, 170);
    private cErorLabel peringatan           = new cErorLabel("*Buruan Bayar sebelum di sewa orang lain :D", 40, 570, 400, false);

    public pesananAndaViews(Integer id){
        super("Beranda Customer");
        idCustomer = id;
        roleText.setText("Customer | "+ model.getNamaCustomer(id));

        menuPesananAnda.setBackground(cColor.TOSKA);
        menuPesananAnda.setForeground(cColor.PUTIH);
        menuPesananAnda.setSidebarAktif();
        menuText.setText("Pesanan Anda");
        tblPesananAnda = new cTable(model.getAllPesananAnda(idCustomer));
        tblPesananAnda.getColumnModel().getColumn(0).setMinWidth(0);
        tblPesananAnda.getColumnModel().getColumn(0).setMaxWidth(0);
        tblPesananAnda.getColumnModel().getColumn(0).setWidth(0);
        tblPesananAnda.getColumnModel().getColumn(1).setMinWidth(0);
        tblPesananAnda.getColumnModel().getColumn(1).setMaxWidth(0);
        tblPesananAnda.getColumnModel().getColumn(1).setWidth(0);
        tblPesananAnda.getColumnModel().getColumn(2).setMinWidth(0);
        tblPesananAnda.getColumnModel().getColumn(2).setMaxWidth(0);
        tblPesananAnda.getColumnModel().getColumn(2).setWidth(0);
        spPesananAnda = new cScrollPane(tblPesananAnda, 23, 35, 856, 321);
        labelImageBeranda.setBounds(34, -16, 231, 121);

        tblPesananAnda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                int selectedIndex = tblPesananAnda.getSelectedRow();

                if (selectedIndex != -1) {
                    String statusKendaraan = String.valueOf(tblPesananAnda.getValueAt(selectedIndex, 8));

                    if ("Belum Bayar".equalsIgnoreCase(statusKendaraan)) {
                        btnBayar.setVisible(true);
                        btnBatalkan.setVisible(true);
                        peringatan.setVisible(true);
                        btnKembalikan.setVisible(false);
                    }else if ("On Road".equalsIgnoreCase(statusKendaraan)) {
                        btnBayar.setVisible(false);
                        btnBatalkan.setVisible(false);
                        peringatan.setVisible(false);
                        btnKembalikan.setVisible(true);
                    }else if ("Selesai".equalsIgnoreCase(statusKendaraan)) {
                        btnBayar.setVisible(false);
                        btnBatalkan.setVisible(false);
                        peringatan.setVisible(false);
                        btnKembalikan.setVisible(false);
                    }
                }
            }
        });

        btnBayar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                int selectedIndex = tblPesananAnda.getSelectedRow();
                int idPenyewaan = Integer.valueOf(String.valueOf(tblPesananAnda.getValueAt(selectedIndex, 1)));
                int idKendaraan = Integer.valueOf(String.valueOf(tblPesananAnda.getValueAt(selectedIndex, 2)));
                int totalBiaya = Integer.valueOf(String.valueOf(tblPesananAnda.getValueAt(selectedIndex, 7)));
                controller.showFormPembayaran(idCustomer,idKendaraan, idPenyewaan, totalBiaya);
                pesananAndaViews.this.setVisible(false);
            }
        });

        btnBatalkan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                Object[] options = { "YAKIN", "BATAL" };
                int Konfirmasi = JOptionPane.showOptionDialog(null, "Yakin nih mau di batalkan?", "Konfirmasi Pembatalan",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, options, options[0]);

                if (Konfirmasi == 0) {
                    int selectedIndex = tblPesananAnda.getSelectedRow();
                    int idPenyewaan = Integer.valueOf(String.valueOf(tblPesananAnda.getValueAt(selectedIndex, 1)));
                    model.deletePesananAnda(idPenyewaan);
                    model.deletePenyewaan(idPenyewaan);
                }
            }
        });

        btnKembalikan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                JOptionPane.showMessageDialog(pesananAndaViews.this, "Terima kasih yaa, jangan lupa sewa di kami lagi :D", "TERIMA KASIH", JOptionPane.INFORMATION_MESSAGE);
                int selectedIndex = tblPesananAnda.getSelectedRow();
                int idPenyewaan = Integer.valueOf(String.valueOf(tblPesananAnda.getValueAt(selectedIndex, 1)));
                model.updatePesananSelesai(idPenyewaan);
                model.updateFilterPenyewaan(idPenyewaan);
            }
        });
        
        ButtonGroup groupRdPesananAnda = new ButtonGroup();
        groupRdPesananAnda.add(rd1PesananAnda);
        groupRdPesananAnda.add(rd2PesananAnda);
        groupRdPesananAnda.add(rd3PesananAnda);
        groupRdPesananAnda.add(rd4PesananAnda);
        rd1PesananAnda.setSelected(true);

        rd1PesananAnda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                tblPesananAnda.setModel(model.getAllPesananAnda(idCustomer));
                tblPesananAnda.getColumnModel().getColumn(0).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setWidth(0);
            }
        });
        rd2PesananAnda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                tblPesananAnda.setModel(model.getAllPesananAndaOnRoad(idCustomer));
                tblPesananAnda.getColumnModel().getColumn(0).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setWidth(0);
            }
        });
        rd3PesananAnda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                tblPesananAnda.setModel(model.getAllPesananAndaSelesai(idCustomer));
                tblPesananAnda.getColumnModel().getColumn(0).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setWidth(0);
            }
        });
        rd4PesananAnda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                tblPesananAnda.setModel(model.getAllPesananAndaBelumBayar(idCustomer));
                tblPesananAnda.getColumnModel().getColumn(0).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(0).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(1).setWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMinWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setMaxWidth(0);
                tblPesananAnda.getColumnModel().getColumn(2).setWidth(0);
            }
        });

        menuDaftarKendaraan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanCustomer(idCustomer);
                pesananAndaViews.this.setVisible(false);
            }
        });
        menuRiwayatPesanan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showRiwayatPesanan(idCustomer);
                pesananAndaViews.this.setVisible(false);
            }
        });
        menuAkun.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showAkun(idCustomer);
                pesananAndaViews.this.setVisible(false);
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
                    pesananAndaViews.this.setVisible(false);
                }
            }
        });
        sideBar.add(menuDaftarKendaraan);
        sideBar.add(menuPesananAnda);
        sideBar.add(menuRiwayatPesanan);
        sideBar.add(menuAkun);
        sideBar.add(menuLogout);
        sideBar.add(labelImageBeranda);
        contentBeranda.add(spPesananAnda);
        contentBeranda.add(rd1PesananAnda);
        contentBeranda.add(rd2PesananAnda);
        contentBeranda.add(rd3PesananAnda);
        contentBeranda.add(rd4PesananAnda);
        contentBeranda.add(btnKembalikan);
        contentBeranda.add(btnBatalkan);
        contentBeranda.add(btnBayar);
        mainBeranda.add(peringatan);
        btnKembalikan.setVisible(false);
        btnBatalkan.setVisible(false);
        btnBayar.setVisible(false);
        peringatan.setVisible(false);
        setVisible(true);
    }

}
