package com.views;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.program.controller;
import com.program.model;
import com.tamplates.cBerandaFrame;
import com.partials.*;

public class formPembayaranViews extends cBerandaFrame{

    Integer idCustomer = null;

    private ImageIcon imageSecBeranda        = new ImageIcon(new ImageIcon("C:\\KULIAH\\SEMESTER 3\\PBO\\CPK 2\\icon\\gorent ngadek.png").getImage().getScaledInstance(720, 720, Image.SCALE_SMOOTH));
    private JLabel labelImageSecBeranda      = new JLabel(imageSecBeranda);

    //komponen form pembayaran
    private cFormLabel labelTotalBiaya       = new cFormLabel("Total Biaya : ", 22, 15, 180, false);
    private cFormLabel labelValueTotalBiaya  = new cFormLabel("", 190, 15, 200, false);
    private cFormLabel labelMetodePembayaran = new cFormLabel("Metode Pembayaran : ", 22, 84, 300, false);
    private cFormLabel labelInputJumlahBayar = new cFormLabel("Input Jumlah Bayar : ", 22, 151, 300, false);
    private cTextField txtInputJumlahBayar   = new cTextField(290, 147, 300, false);
    private cErorLabel erorInputJumlahBayar  = new cErorLabel("input bayar tidak boleh kosong!", 603, 158, 300, false);
    private cToskaButton btnBayar            = new cToskaButton("Bayar", 22, 413,200);
    private cRedButton btnBatal2             = new cRedButton("Batal", 240, 413,200);
    private cComboBox cbMetodePembayaran;
    
    public formPembayaranViews(Integer id, int idKendaraan, int idPenyewaan, int totalBiaya){

        super("Beranda Customer");
        idCustomer = id;
        roleText.setText("Customer | "+ model.getNamaCustomer(id));

        menuText.setText("Form Pembayaran");
        String [] isiCb = {"BCA","BRI","BNI"};
        cbMetodePembayaran = new cComboBox(isiCb, 309, 80);
        labelImageSecBeranda.setBounds(0, 0, 300, 720);
        labelValueTotalBiaya.setForeground(cColor.MERAH);
        labelValueTotalBiaya.setText(String.valueOf(totalBiaya));
        sideBar.add(labelImageSecBeranda);
        contentBeranda.add(cbMetodePembayaran);
        contentBeranda.add(labelTotalBiaya);
        contentBeranda.add(labelValueTotalBiaya);
        contentBeranda.add(labelMetodePembayaran);
        contentBeranda.add(labelInputJumlahBayar);
        contentBeranda.add(txtInputJumlahBayar);
        contentBeranda.add(btnBayar);
        contentBeranda.add(btnBatal2);
        btnBayar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent ae){
                String metodeDipilih = (String)cbMetodePembayaran.getSelectedItem();
                if (txtInputJumlahBayar.getText().equalsIgnoreCase("")){
                    formPembayaranViews.this.setVisible(false);
                    contentBeranda.add(erorInputJumlahBayar);
                    formPembayaranViews.this.setVisible(true);
                }
                int inputJumlahBayar = Integer.valueOf(txtInputJumlahBayar.getText());
                if (inputJumlahBayar != totalBiaya) {
                    JOptionPane.showMessageDialog(formPembayaranViews.this, "Input jumlah yang bener woee!!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(formPembayaranViews.this, "Pembayaran Berhasil, Hati-hati di jalan!:D", "SELAMAT", JOptionPane.INFORMATION_MESSAGE);
                    model.formPembayaran(idPenyewaan, totalBiaya, inputJumlahBayar, metodeDipilih);
                    model.deleteCepetCepetan(idCustomer, idKendaraan);
                    controller.showPesananAnda(idCustomer);
                    formPembayaranViews.this.setVisible(false);
                }
            }
        });
        btnBatal2.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me){
                controller.showDaftarKendaraanCustomer(idCustomer);
                formPembayaranViews.this.setVisible(false);
            }
        });
    }

}
