package com.views;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.concurrent.TimeUnit;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.program.controller;
import com.program.model;
import com.tamplates.cBerandaFrame;
import com.partials.*;


public class formPenyewaanViews extends cBerandaFrame{

    Integer idCustomer = null;

    private ImageIcon imageSecBeranda           = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\gorent ngadek.png").getImage().getScaledInstance(720, 720, Image.SCALE_SMOOTH));
    private JLabel labelImageSecBeranda         = new JLabel(imageSecBeranda);
    
    //komponen form penyewaan
    private cFormLabel labelNoPlat              = new cFormLabel("No.Plat : ", 22, 15, 115, false);
    private cFormLabel labelValueNoPlat         = new cFormLabel("", 137, 15, 200, false);
    private cFormLabel labelNamaKendaraan       = new cFormLabel("Nama Kendaraan : ", 22, 82, 250, false);
    private cFormLabel labelValueNamaKendaraan  = new cFormLabel("", 272, 82, 250, false);
    private cFormLabel labelTanggalSewa         = new cFormLabel("Tanggal Sewa : ", 22, 149, 200, false);
    private cFormLabel labelTanggalKembali      = new cFormLabel("Tanggal Kembali : ", 22, 216, 250, false);
    private cFormLabel labelJenisPaket          = new cFormLabel("Jenis Paket : ", 22, 283, 200, false);
    private cFormLabel labelValueHargaPaket     = new cFormLabel("+100k", 400, 283, 250, false);
    private cToskaButton btnSewa                = new cToskaButton("Sewa", 22, 413,200);
    private cRedButton btnBatal                 = new cRedButton("Batal", 240, 413,200);
    private cDatePicker txtTanggalSewa          = new cDatePicker(224, 145, 200);
    private cDatePicker txtTanggalKembali       = new cDatePicker(258, 212, 200);
    private cErorLabel erorTanggalSewa          = new cErorLabel("Tanggal sewa tidak boleh kosong!", 437, 158, 300, false);
    private cErorLabel erorTanggalKembali       = new cErorLabel("Tanggal kembali tidak boleh kosong!", 471, 224, 300, false);
    private cComboBox cbJenisPaket;

    public formPenyewaanViews(Integer id, int idKendaraan, String valueNoPlatKendaraan, String valueNamaKendaraan, int hargaKendaraanTerpilih){
        super("Beranda Customer");
        idCustomer = id;
        roleText.setText("Customer | "+ model.getNamaCustomer(id));

        txtTanggalSewa.setDate(null);
        txtTanggalKembali.setDate(null);
        menuText.setText("Form Penyewaan");
        String [] isiCb = {"Tanpa Sopir","Dengan Sopir"};
        cbJenisPaket = new cComboBox(isiCb, 189,279);
        labelImageSecBeranda.setBounds(0, 0, 300, 720);
        labelValueNoPlat.setText(valueNoPlatKendaraan);
        labelValueNamaKendaraan.setText(valueNamaKendaraan);
        labelValueNoPlat.setForeground(cColor.MERAH);
        labelValueNamaKendaraan.setForeground(cColor.MERAH);
        labelValueHargaPaket.setForeground(cColor.MERAH);

        cbJenisPaket.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae){
                String paketDipilih = (String)cbJenisPaket.getSelectedItem();
                if (paketDipilih.equals("Dengan Sopir")) {
                    labelValueHargaPaket.setVisible(true);
                }else{
                    labelValueHargaPaket.setVisible(false);
                }
            }
        });

        btnBatal.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanCustomer(idCustomer);
                formPenyewaanViews.this.setVisible(false);
            }
        });
        btnSewa.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){

                java.util.Date tanggalSewa = txtTanggalSewa.getDate();
                java.util.Date tanggalKembali = txtTanggalKembali.getDate();

                if (tanggalSewa == null ||
                    tanggalKembali == null) {
                    formPenyewaanViews.this.setVisible(false);
                    if (tanggalSewa == null) {
                        contentBeranda.add(erorTanggalSewa);
                    }
                    if (tanggalKembali == null) {
                        contentBeranda.add(erorTanggalKembali);
                    }
                    formPenyewaanViews.this.setVisible(true);
                }
                java.sql.Date sqlTanggalSewa = new java.sql.Date(tanggalSewa.getTime());
                java.sql.Date sqlTanggalKembali = new java.sql.Date(tanggalKembali.getTime());
                String paketDipilih = (String)cbJenisPaket.getSelectedItem();
                if (model.verifyPesanan(idCustomer, idKendaraan, sqlTanggalSewa, sqlTanggalKembali, paketDipilih)) {
                    JOptionPane.showMessageDialog(formPenyewaanViews.this, "Form penyewaan sudah tersedia di Pesanan Anda!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                }else{
                    //hitung durasi hari
                    long diffInMillis = tanggalKembali.getTime() - tanggalSewa.getTime();
                    long diffInDays = TimeUnit.MILLISECONDS.toDays(diffInMillis);
                    // hitung harga kendaraan
                    int hargaKendaraan = hargaKendaraanTerpilih;
                    //harga tambahan paket
                    int biayaTambahan = 0;
                    if (paketDipilih.equals("Dengan Sopir")) {
                        biayaTambahan = 100_000 * (int)diffInDays;
                    }
                    //total biaya
                    int totalBiaya = (int) (biayaTambahan + (hargaKendaraan * diffInDays));
                    model.formPenyewaanKendaraan(idCustomer, idKendaraan, sqlTanggalSewa, sqlTanggalKembali, paketDipilih, totalBiaya);
                    controller.showFormPesananSiap(idCustomer, idKendaraan, hargaKendaraan, valueNoPlatKendaraan, valueNamaKendaraan, sqlTanggalSewa, sqlTanggalKembali, paketDipilih, totalBiaya, String.valueOf(diffInDays), biayaTambahan);
                    formPenyewaanViews.this.setVisible(false);
                }
            }
        });

        sideBar.add(labelImageSecBeranda);
        contentBeranda.add(cbJenisPaket);
        contentBeranda.add(labelNoPlat);
        contentBeranda.add(labelNamaKendaraan);
        contentBeranda.add(labelTanggalSewa);
        contentBeranda.add(txtTanggalSewa);
        contentBeranda.add(labelTanggalKembali);
        contentBeranda.add(txtTanggalKembali);
        contentBeranda.add(labelJenisPaket);
        contentBeranda.add(btnSewa);
        contentBeranda.add(btnBatal);
        contentBeranda.add(labelValueNoPlat);
        contentBeranda.add(labelValueNamaKendaraan);
        contentBeranda.add(labelValueHargaPaket);
        labelValueHargaPaket.setVisible(false);
        setVisible(true);
    }

}
