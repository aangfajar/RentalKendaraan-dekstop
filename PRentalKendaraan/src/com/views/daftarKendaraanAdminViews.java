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

public class daftarKendaraanAdminViews extends cBerandaFrame{

    Integer idAdmin = null;

    private ImageIcon imageBeranda              = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
    private JLabel labelImageBeranda            = new JLabel(imageBeranda);

    //komponen sidebar menu
    private cSidebarMenu menuBeranda            = new cSidebarMenu("Beranda", 89);
    private cSidebarMenu menuDaftarKendaraan    = new cSidebarMenu("Daftar Kendaraan", 139);
    private cSidebarMenu menuDaftarPelanggan    = new cSidebarMenu("Daftar Pelanggan", 189);
    private cSidebarMenu menuRiwayatTransaksi   = new cSidebarMenu("Riwayat Transkasi", 239);
    private cSidebarMenu menuLogout             = new cSidebarMenu("Logout", 289);

    //komponen daftar kendaraan
    private cScrollPane spDaftarKendaraan;
    private cTable tblDaftarKendaraan;
    private cTextField pencarianDaftarKendaraan = new cTextField(473, 19, 467, false);
    private cToskaButton btnTambah              = new cToskaButton("Tambah", 23, 403, 200);
    private cRedButton btnUbah                  = new cRedButton("Ubah", 240, 403, 200);
    private cRedButton btnHapus                 = new cRedButton("Hapus", 680, 403, 200);
    private cRadioButton rd1DaftarKendaraan     = new cRadioButton("Semua", "semua", 23, 1, 100);
    private cRadioButton rd2DaftarKendaraan     = new cRadioButton("Tersedia", "tersedia", 142, 1, 112);

    public daftarKendaraanAdminViews(Integer id){

        super("Beranda Admin");
        idAdmin = id;
        roleText.setText("Admin | "+model.getNamaAdmin(id));

        pencarianDaftarKendaraan.setText("");
        menuDaftarKendaraan.setBackground(cColor.TOSKA);
        menuDaftarKendaraan.setForeground(cColor.PUTIH);
        menuDaftarKendaraan.setSidebarAktif();
        menuText.setText("Daftar Kendaraan");
        tblDaftarKendaraan = new cTable(model.getAllDaftarKendaraan());
        tblDaftarKendaraan.getColumnModel().getColumn(0).setMinWidth(0);
        tblDaftarKendaraan.getColumnModel().getColumn(0).setMaxWidth(0);
        tblDaftarKendaraan.getColumnModel().getColumn(0).setWidth(0);
        spDaftarKendaraan = new cScrollPane(tblDaftarKendaraan, 23, 35, 856, 321);
        labelImageBeranda.setBounds(34, -16, 231, 121);
        labelImageBeranda.setVisible(true);

        ButtonGroup groupRdDaftarKendaraan = new ButtonGroup();
        groupRdDaftarKendaraan.add(rd1DaftarKendaraan);
        groupRdDaftarKendaraan.add(rd2DaftarKendaraan);
        rd1DaftarKendaraan.setSelected(true);

        tblDaftarKendaraan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                int selectedIndex = tblDaftarKendaraan.getSelectedRow();

                if (selectedIndex != -1) {
                    String statusKendaraan = String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex, 6));

                    if ("Tersedia".equalsIgnoreCase(statusKendaraan)) {
                        btnUbah.setVisible(true);
                        btnHapus.setVisible(true);
                    }else{
                        btnUbah.setVisible(false);
                        btnHapus.setVisible(false);
                    }
                }
            }
        });

        rd1DaftarKendaraan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                filterSearchDaftarKendaraan.filter = "semua";
                tblDaftarKendaraan.setModel(filterSearchDaftarKendaraan.search());
                tblDaftarKendaraan.getColumnModel().getColumn(0).setMinWidth(0);
                tblDaftarKendaraan.getColumnModel().getColumn(0).setMaxWidth(0);
                tblDaftarKendaraan.getColumnModel().getColumn(0).setWidth(0);
            }
        });
        rd2DaftarKendaraan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                filterSearchDaftarKendaraan.filter = "tersedia";
                tblDaftarKendaraan.setModel(filterSearchDaftarKendaraan.search());
                tblDaftarKendaraan.getColumnModel().getColumn(0).setMinWidth(0);
                tblDaftarKendaraan.getColumnModel().getColumn(0).setMaxWidth(0);
                tblDaftarKendaraan.getColumnModel().getColumn(0).setWidth(0);
            }
        });
        pencarianDaftarKendaraan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae){
                filterSearchDaftarKendaraan.keyword = pencarianDaftarKendaraan.getText();
                tblDaftarKendaraan.setModel(filterSearchDaftarKendaraan.search());
                tblDaftarKendaraan.getColumnModel().getColumn(0).setMinWidth(0);
                tblDaftarKendaraan.getColumnModel().getColumn(0).setMaxWidth(0);
                tblDaftarKendaraan.getColumnModel().getColumn(0).setWidth(0);
            }
        });
        
        btnTambah.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showFormTambahKendaraan(idAdmin);
                daftarKendaraanAdminViews.this.setVisible(false);
            }
        });
        btnUbah.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                int selectedIndex = tblDaftarKendaraan.getSelectedRow();

                int idKendaraanTerpilih = Integer.valueOf(String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,0)));
                String noPlatTerpilih = String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,1));
                String merkTerpilih = String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,2));
                String modelKendaraanTerpilih = String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,3));
                int tahunProduksiTerpilih = Integer.valueOf(String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,4)));
                int hargaPerHariTerpilih = Integer.valueOf(String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,5)));

                controller.showFormUbahKendaraan(idAdmin, idKendaraanTerpilih, noPlatTerpilih, merkTerpilih, modelKendaraanTerpilih, tahunProduksiTerpilih, hargaPerHariTerpilih);
                daftarKendaraanAdminViews.this.setVisible(false);
            }
        });

        btnHapus.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                Object[] options = { "YAKIN", "BATAL" };
                int Konfirmasi = JOptionPane.showOptionDialog(null, "Yakin nih mau di batalkan?", "Konfirmasi Pembatalan",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, options, options[0]);

                if (Konfirmasi == 0) {
                    int selectedIndex = tblDaftarKendaraan.getSelectedRow();
                    int idKendaraan = Integer.valueOf(String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex, 0)));
                    model.deleteKendaraan(idKendaraan);
                }
            }
        });

        menuBeranda.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showBerandaAdmin(idAdmin);
                daftarKendaraanAdminViews.this.setVisible(false);
            }
        });
        menuDaftarPelanggan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarPelanggan(idAdmin);
                daftarKendaraanAdminViews.this.setVisible(false);
            }
        });
        menuRiwayatTransaksi.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showRiwayatTransaksi(idAdmin);
                daftarKendaraanAdminViews.this.setVisible(false);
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
        mainBeranda.add(pencarianDaftarKendaraan);
        contentBeranda.add(spDaftarKendaraan);
        contentBeranda.add(rd1DaftarKendaraan);
        contentBeranda.add(rd2DaftarKendaraan);
        contentBeranda.add(btnTambah);
        contentBeranda.add(btnUbah);
        contentBeranda.add(btnHapus);
        sideBar.add(menuBeranda);
        sideBar.add(menuDaftarKendaraan);
        sideBar.add(menuDaftarPelanggan);
        sideBar.add(menuRiwayatTransaksi);
        sideBar.add(menuLogout);
        btnUbah.setVisible(false);
        btnHapus.setVisible(false);

    }
}
