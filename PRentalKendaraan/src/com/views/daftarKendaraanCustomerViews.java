package com.views;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

public class daftarKendaraanCustomerViews extends cBerandaFrame{

    Integer idCustomer = null;

    //komponen gambar
    private ImageIcon imageBeranda              = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\logo text gorent.png").getImage().getScaledInstance(231, 231, Image.SCALE_SMOOTH));
    private JLabel labelImageBeranda            = new JLabel(imageBeranda);

    //komponen sidebar menu 
    private cSidebarMenu menuDaftarKendaraan    = new cSidebarMenu("Daftar Kendaraan", 89);
    private cSidebarMenu menuPesananAnda        = new cSidebarMenu("Pesanan Anda", 139);
    private cSidebarMenu menuRiwayatPesanan     = new cSidebarMenu("Riwayat Pesanan", 189);
    private cSidebarMenu menuAkun               = new cSidebarMenu("Akun", 239);
    private cSidebarMenu menuLogout             = new cSidebarMenu("Logout", 289);

    //komponen daftarKendaraan
    private cScrollPane spDaftarKendaraan;
    private cTable tblDaftarKendaraan;
    private cTextField pencarianDaftarKendaraan = new cTextField(473, 19, 467, false);
    private cToskaButton btnPesan               = new cToskaButton("Pesan", 23, 403, 200);
    private cRadioButton rd1DaftarKendaraan     = new cRadioButton("Semua", "semua", 23, 1, 100);
    private cRadioButton rd2DaftarKendaraan     = new cRadioButton("Tersedia", "tersedia", 142, 1, 112);

    public daftarKendaraanCustomerViews(Integer id){

        super("Beranda Customer");
        idCustomer = id;
        roleText.setText("Customer | "+ model.getNamaCustomer(id));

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

        btnPesan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                int selectedIndex = tblDaftarKendaraan.getSelectedRow();

                if (selectedIndex == -1) {
                    JOptionPane.showMessageDialog(daftarKendaraanCustomerViews.this, "Pilih Kendaraan Terlebih Dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);

                }
                String statusKendaraan = String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex, 6));
                if ("Tersewa".equalsIgnoreCase(statusKendaraan)) {
                    JOptionPane.showMessageDialog(daftarKendaraanCustomerViews.this, "Kendaraan Sudah Tersewa!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                }else{
                    int idKendaraanTerpilih = Integer.valueOf(String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,0)));
                    String noPlatTerpilih =  String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,1));
                    String namaKendaraanTerpilih =  String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,3));
                    int hargaPerHariTerpilih = Integer.valueOf(String.valueOf(tblDaftarKendaraan.getValueAt(selectedIndex,5)));
                    controller.showFormPenyewaan(idCustomer, idKendaraanTerpilih, noPlatTerpilih, namaKendaraanTerpilih, hargaPerHariTerpilih);
                    daftarKendaraanCustomerViews.this.setVisible(false);
                }
            }
        });

        menuPesananAnda.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showPesananAnda(idCustomer);
                daftarKendaraanCustomerViews.this.setVisible(false);
            }
        });
        menuRiwayatPesanan.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showRiwayatPesanan(idCustomer);
                daftarKendaraanCustomerViews.this.setVisible(false);
            }
        });
        menuAkun.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showAkun(idCustomer);
                daftarKendaraanCustomerViews.this.setVisible(false);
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
                    daftarKendaraanCustomerViews.this.setVisible(false);
                }
            }
        });
        sideBar.add(menuDaftarKendaraan);
        sideBar.add(menuPesananAnda);
        sideBar.add(menuRiwayatPesanan);
        sideBar.add(menuAkun);
        sideBar.add(menuLogout);
        sideBar.add(labelImageBeranda);
        mainBeranda.add(pencarianDaftarKendaraan);
        contentBeranda.add(spDaftarKendaraan);
        contentBeranda.add(rd1DaftarKendaraan);
        contentBeranda.add(rd2DaftarKendaraan);
        contentBeranda.add(btnPesan);
        setVisible(true);

    }

}
