package com.views;

import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import com.tamplates.cBerandaFrame;
import com.partials.*;
import com.program.controller;
import com.program.model;

public class formPesananSiap extends cBerandaFrame{

    Integer idCustomer = null;

    private ImageIcon imageSecBeranda           = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\gorent ngadek.png").getImage().getScaledInstance(720, 720, Image.SCALE_SMOOTH));
    private JLabel labelImageSecBeranda         = new JLabel(imageSecBeranda);

    private cFormLabel labelNoPlat              = new cFormLabel("No.Plat                        : ", 22, 15, 250, false);
    private cFormLabel labelValueNoPlat         = new cFormLabel("", 270, 15, 200, false);
    private cFormLabel labelNamaKendaraan       = new cFormLabel("Nama Kendaraan  : ", 22, 82, 250, false);
    private cFormLabel labelValueNamaKendaraan  = new cFormLabel("", 270, 82, 250, false);
    private cFormLabel labelTanggalSewa         = new cFormLabel("Tanggal Sewa          : ", 22, 149, 250, false);
    private cFormLabel labelValueTanggalSewa    = new cFormLabel("", 273, 149, 200, false);
    private cFormLabel labelTanggalKembali      = new cFormLabel("Tanggal Kembali    : ", 22, 216, 250, false);
    private cFormLabel labelValueTanggalKembali = new cFormLabel("", 273, 216, 250, false);
    private cFormLabel labelJenisPaket          = new cFormLabel("Jenis Paket               : ", 22, 283, 250, false);
    private cFormLabel labelValueJenisPaket     = new cFormLabel("", 270, 283, 250, false);
    private cFormLabel labelDurasiHari          = new cFormLabel("Durasi Hari               : ", 22, 350, 250, false);
    private cFormLabel labelValueDurasiHari     = new cFormLabel("", 270, 350, 250, false);
    private cFormLabel labelTotalBiaya          = new cFormLabel("Total Biaya :", 592, 415, 150, false);
    private cFormLabel labelValueTotalBiaya     = new cFormLabel("", 752, 415, 250, false);
    private cToskaButton btnBayar               = new cToskaButton("Bayar Sekarang", 22, 413,220);
    private cRedButton btnNantiAja              = new cRedButton("Nanti Aja", 260, 413,200);
    private cErorLabel infoHargaPerHari         = new cErorLabel("Harga/Hari              :", 592, 374, 150, false);
    private cErorLabel valueInfoHargaPerHari    = new cErorLabel("", 746, 374, 100, false);
    private cErorLabel infoPaket                = new cErorLabel("Paket                         :", 592, 397, 150, false);
    private cErorLabel valueInfoPaket           = new cErorLabel("", 746, 397, 100, false);

    public formPesananSiap(Integer id, 
                            int idKendaraan,
                            int hargaKendaraan, 
                            String valueNoPlatKendaraan, 
                            String valueNamaKendaraan, 
                            java.util.Date tanggalSewa, 
                            java.util.Date tanggalKembali, 
                            String paket,
                            int totalBiaya,
                            String durasiHari,
                            int biayaTambahan){
        super("Beranda Customer");
        idCustomer = id;
        roleText.setText("Customer | "+ model.getNamaCustomer(id));
        menuText.setText("Pesanan Siap!");

        labelImageSecBeranda.setBounds(0, 0, 300, 720);
        labelValueNoPlat.setForeground(cColor.MERAH);
        labelValueNamaKendaraan.setForeground(cColor.MERAH);
        labelValueTanggalSewa.setForeground(cColor.MERAH);
        labelValueTanggalKembali.setForeground(cColor.MERAH);
        labelValueJenisPaket.setForeground(cColor.MERAH);
        labelValueTotalBiaya.setForeground(cColor.MERAH);
        labelValueDurasiHari.setForeground(cColor.MERAH);

        infoHargaPerHari.setForeground(cColor.ABUABU);
        infoPaket.setForeground(cColor.ABUABU);

        labelValueDurasiHari.setText(durasiHari + " Hari");
        labelValueNoPlat.setText(valueNoPlatKendaraan);
        labelValueNamaKendaraan.setText(valueNamaKendaraan);
        labelValueTanggalSewa.setText(String.valueOf(tanggalSewa));
        labelValueTanggalKembali.setText(String.valueOf(tanggalKembali));
        labelValueJenisPaket.setText(String.valueOf(paket));
        labelValueTotalBiaya.setText(String.valueOf(totalBiaya));
        valueInfoHargaPerHari.setText(String.valueOf(hargaKendaraan)+" X"+durasiHari);
        
        if (paket.equals("Dengan Sopir")) {
            valueInfoPaket.setText(String.valueOf(biayaTambahan));
        }else{
            valueInfoPaket.setText("0");
        }

        btnBayar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me) {
                controller.showFormPembayaran(idCustomer, idKendaraan, model.getIdPenyewaan(idCustomer, idKendaraan, tanggalSewa, tanggalKembali, paket), totalBiaya);
                formPesananSiap.this.setVisible(false);
            }
        });
        btnNantiAja.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showPesananAnda(idCustomer);
                formPesananSiap.this.setVisible(false);
            }
        });

        sideBar.add(labelImageSecBeranda);
        contentBeranda.add(labelNoPlat);
        contentBeranda.add(labelValueNoPlat);
        contentBeranda.add(labelNamaKendaraan);
        contentBeranda.add(labelValueNamaKendaraan);
        contentBeranda.add(labelTanggalSewa);
        contentBeranda.add(labelValueTanggalSewa);
        contentBeranda.add(labelTanggalKembali);
        contentBeranda.add(labelValueTanggalKembali);
        contentBeranda.add(labelJenisPaket);
        contentBeranda.add(labelValueJenisPaket);
        contentBeranda.add(labelTotalBiaya);
        contentBeranda.add(labelValueTotalBiaya);
        contentBeranda.add(labelDurasiHari);
        contentBeranda.add(labelValueDurasiHari);
        contentBeranda.add(btnBayar);
        contentBeranda.add(btnNantiAja);
        contentBeranda.add(infoHargaPerHari);
        contentBeranda.add(infoPaket);
        contentBeranda.add(valueInfoHargaPerHari);
        contentBeranda.add(valueInfoPaket);
    }

}
