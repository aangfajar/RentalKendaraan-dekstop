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

public class formUbahKendaraanViews extends cBerandaFrame{

    Integer idAdmin = null;

    private ImageIcon imageSecBeranda        = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\gorent ngadek.png").getImage().getScaledInstance(720, 720, Image.SCALE_SMOOTH));
    private JLabel labelImageSecBeranda      = new JLabel(imageSecBeranda);

    //komponen form tambah kendaraan
    private cFormLabel labelMerkKendaraan    = new cFormLabel("Merk Kendaraan", 22, 13, 400, false);
    private cFormLabel labelNoPlat           = new cFormLabel("Nomor Plat", 450, 13, 400, false);
    private cFormLabel labelModelKendaraan   = new cFormLabel("Model Kendaraan", 22, 106, 400, false);
    private cFormLabel labelTahunProduksi    = new cFormLabel("Tahun Produksi", 22, 199, 400, false);
    private cFormLabel labelHargaPerHari     = new cFormLabel("Harga Perhari", 22, 292, 400, false);
    private cTextField txtNoPlat             = new cTextField(450, 49, 250, false);
    private cErorLabel erorNoPlat            = new cErorLabel("Tidak boleh kosong!", 711, 60, 400, false);
    private cTextField txtMerkKendaraan      = new cTextField(22, 49, 250, false);
    private cErorLabel erorMerkKendaraan     = new cErorLabel("Tidak boleh kosong!", 280, 60, 400, false);
    private cTextField txtModelKendaraan     = new cTextField(22, 142, 250, false);
    private cErorLabel erorModelKendaraan    = new cErorLabel("Tidak boleh kosong!", 280, 153, 400, false);
    private cTextField txtTahunProduksi      = new cTextField(22, 235, 250, false);
    private cErorLabel erorTahunProduksi     = new cErorLabel("Tidak boleh kosong!", 280, 246, 400, false);
    private cTextField txtHargaPerHari       = new cTextField(22, 328, 250, false);
    private cErorLabel erorHargaPerHari      = new cErorLabel("Tidak boleh kosong!", 280, 339, 400, false);
    private cToskaButton btnUbah             = new cToskaButton("Ubah", 22, 405, 200);
    private cRedButton btnBatal              = new cRedButton("Batal", 240, 405, 200);
    
    public formUbahKendaraanViews(Integer id, int idKendaraan,String noPlat, String merk, String modelKendaraan, int tahunProduksi, int hargaPerHari){

        super("Beranda Admin");
        idAdmin = id;
        roleText.setText("Admin | "+model.getNamaAdmin(id));

        menuText.setText("Ubah Data Kendaraan");
        txtNoPlat.setText(noPlat);
        txtMerkKendaraan.setText(merk);
        txtModelKendaraan.setText(modelKendaraan);
        txtTahunProduksi.setText(String.valueOf(tahunProduksi));
        txtHargaPerHari.setText(String.valueOf(hargaPerHari));
        labelImageSecBeranda.setBounds(0, 0, 300, 720);

        btnUbah.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){

                String merk = txtMerkKendaraan.getText();
                String modelKendaraan = txtModelKendaraan.getText();
                String tahunProduksi = txtTahunProduksi.getText();
                String hargaPerHari = txtHargaPerHari.getText();
                String noPlat = txtNoPlat.getText();
                
                if (merk.equalsIgnoreCase("")||
                    modelKendaraan.equalsIgnoreCase("")||
                    tahunProduksi.equalsIgnoreCase("")||
                    hargaPerHari.equalsIgnoreCase("")||
                    noPlat.equalsIgnoreCase("")){
                    formUbahKendaraanViews.this.setVisible(false);
                    if (merk.equalsIgnoreCase("")) {
                        contentBeranda.add(erorMerkKendaraan);
                    }else{
                        contentBeranda.remove(erorMerkKendaraan);
                    }
                    if (modelKendaraan.equalsIgnoreCase("")) {
                        contentBeranda.add(erorModelKendaraan);
                    }else{
                        contentBeranda.remove(erorModelKendaraan);
                    }
                    if (tahunProduksi.equalsIgnoreCase("")) {
                        contentBeranda.add(erorTahunProduksi);
                    }else{
                        contentBeranda.remove(erorTahunProduksi);
                    }
                    if (hargaPerHari.equalsIgnoreCase("")) {
                        contentBeranda.add(erorHargaPerHari);
                    }else{
                        contentBeranda.remove(erorHargaPerHari);
                    }
                    if (noPlat.equalsIgnoreCase("")) {
                        contentBeranda.add(erorNoPlat);
                    }else{
                        contentBeranda.remove(erorNoPlat);
                    }
                    formUbahKendaraanViews.this.setVisible(true);
                }else{
                    model.updateDataKendaraan(idKendaraan, noPlat, merk, modelKendaraan, Integer.valueOf(tahunProduksi), Integer.valueOf(hargaPerHari));
                }if (model.updateDataKendaraan(idKendaraan, noPlat, merk, modelKendaraan, Integer.valueOf(tahunProduksi), Integer.valueOf(hargaPerHari)) == true) {
                    JOptionPane.showMessageDialog(null, "Kendaraan berhasil di ubah!", "Yeaaayyy", JOptionPane.INFORMATION_MESSAGE);
                    controller.showDaftarKendaraanAdmin(idAdmin);
                    formUbahKendaraanViews.this.setVisible(false);
                }else{            
                    JOptionPane.showMessageDialog(null, "Nomor Plat sudah terdaftar!", "Peringatan", JOptionPane.WARNING_MESSAGE);    
                }
            }
        });

        btnBatal.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanAdmin(idAdmin);
                formUbahKendaraanViews.this.setVisible(false);
            }
        });

        sideBar.add(labelImageSecBeranda);
        contentBeranda.add(labelMerkKendaraan);
        contentBeranda.add(labelModelKendaraan);
        contentBeranda.add(labelTahunProduksi);
        contentBeranda.add(labelHargaPerHari);
        contentBeranda.add(labelNoPlat);
        contentBeranda.add(txtMerkKendaraan);
        contentBeranda.add(txtModelKendaraan);
        contentBeranda.add(txtTahunProduksi);
        contentBeranda.add(txtHargaPerHari);
        contentBeranda.add(txtNoPlat);
        contentBeranda.add(btnUbah);
        contentBeranda.add(btnBatal);

    }

}
