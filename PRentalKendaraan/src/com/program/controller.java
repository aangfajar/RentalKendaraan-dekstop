package com.program;

import com.views.akunViews;
import com.views.berandaAdminViews;
import com.views.daftarKendaraanAdminViews;
import com.views.daftarKendaraanCustomerViews;
import com.views.daftarPelangganViews;
import com.views.formPembayaranViews;
import com.views.formPenyewaanViews;
import com.views.formTambahKendaraanViews;
import com.views.formUbahKendaraanViews;
import com.views.loginAdmin;
import com.views.loginCustomer;
import com.views.pesananAndaViews;
import com.views.formPesananSiap;
import com.views.registerViews;
import com.views.riwayatPesananViews;
import com.views.riwayatTransaksiViews;

public class controller {

    //objek
    private static loginAdmin frameLoginAdmin       = new loginAdmin();
    private static loginCustomer frameLoginCustomer = new loginCustomer();
    private static registerViews frameRegister      = new registerViews();

    //method
    public static void showLoginCustomer(){
        frameRegister.setVisible(false);
        frameLoginAdmin.setVisible(false);
        frameLoginCustomer.setVisible(true);
    }
    public static void showRegisterCustomer(){
        frameLoginCustomer.setVisible(false);
        frameLoginAdmin.setVisible(false);
        frameRegister.setVisible(true);
    }
    public static void showLoginAdmin(){
        frameRegister.setVisible(false);
        frameLoginCustomer.setVisible(false);
        frameLoginAdmin.setVisible(true);
    }
    public static void showDaftarKendaraanCustomer(Integer id){
        frameLoginCustomer.setVisible(false);
        daftarKendaraanCustomerViews frameDaftarKendaraanCustomer = new daftarKendaraanCustomerViews(id);
        frameDaftarKendaraanCustomer.setVisible(true);
    }
    public static void showPesananAnda(Integer id){
        pesananAndaViews framePesananAnda = new pesananAndaViews(id);
        framePesananAnda.setVisible(true);
    }
    public static void showRiwayatPesanan(Integer id){
        riwayatPesananViews frameRiwayatPesanan = new riwayatPesananViews(id);
        frameRiwayatPesanan.setVisible(true);
    }
    public static void showAkun(Integer id){
        akunViews frameAkun = new akunViews(id);
        frameAkun.setVisible(true);
    }
    public static void showFormPenyewaan(Integer id, int idKendaraan, String valueNoPlatKendaraan, String valueNamaKendaraan, int hargaKendaraanTerpilih){
        formPenyewaanViews frameFormPenyewaan = new formPenyewaanViews(id, idKendaraan, valueNoPlatKendaraan, valueNamaKendaraan, hargaKendaraanTerpilih);
        frameFormPenyewaan.setVisible(true);
    }
    public static void showFormPesananSiap(Integer id,int idKendaraan, int hargaKendaraan,String valueNoPlatKendaraan, String valueNamaKendaraan, java.util.Date tanggalSewa, java.util.Date tanggalKembali, String paket, int totalBiaya, String durasiHari, int biayaTambahan){
        formPesananSiap framePesananSiap = new formPesananSiap(id,idKendaraan , hargaKendaraan, valueNoPlatKendaraan, valueNamaKendaraan, tanggalSewa, tanggalKembali, paket, totalBiaya, durasiHari, biayaTambahan);
        framePesananSiap.setVisible(true);
    }
    public static void showFormPembayaran(Integer id, int idKendaraan, int idPenyewaan, int totalBiaya){
        formPembayaranViews frameFormPembayaran = new formPembayaranViews(id, idKendaraan, idPenyewaan, totalBiaya);
        frameFormPembayaran.setVisible(true);
    }
    public static void showBerandaAdmin(Integer id){
        berandaAdminViews frameBerandaAdmin = new berandaAdminViews(id);
        frameBerandaAdmin.setVisible(true);
    }
    public static void showDaftarKendaraanAdmin(Integer id){
        daftarKendaraanAdminViews frameDaftarKendaraanAdmin  = new daftarKendaraanAdminViews(id);
        frameDaftarKendaraanAdmin .setVisible(true);
    }
    public static void showDaftarPelanggan(Integer id){
        daftarPelangganViews frameDaftarPelanggan = new daftarPelangganViews(id);
        frameDaftarPelanggan.setVisible(true);
    }
    public static void showRiwayatTransaksi(Integer id){
        riwayatTransaksiViews frameRiwayatTransaksi = new riwayatTransaksiViews(id);
        frameRiwayatTransaksi.setVisible(true);
    }
    public static void showFormTambahKendaraan(Integer id){
        formTambahKendaraanViews frameFormTambahKendaraan = new formTambahKendaraanViews(id);
        frameFormTambahKendaraan.setVisible(true);
    }
    public static void showFormUbahKendaraan(Integer id, int idKendaraan, String noPlat, String merk, String modelKendaraan, int tahunProduksi, int hargaPerHari){
        formUbahKendaraanViews frameFormUbahKendaraan = new formUbahKendaraanViews(id, idKendaraan, noPlat, merk, modelKendaraan, tahunProduksi, hargaPerHari);
        frameFormUbahKendaraan.setVisible(true);
    }

}
