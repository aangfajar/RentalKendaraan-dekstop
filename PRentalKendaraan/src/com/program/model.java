package com.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.sql.ResultSet;

import javax.swing.table.DefaultTableModel;

public class model {
    
    private static final String DB_URL = "jdbc:mysql://localhost:3306/rentalkendaraan";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    private static Connection koneksi;
    private static Statement statement;

    //method
    private static void connection(){
        try {
            koneksi = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static DefaultTableModel getAllDaftarKendaraan(){
        connection();
        String[] dataHeader = {"id_kendaraan","No.Plat","Merk","Model","Tahun","Harga/Hari", "Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getAllDaftarKendaraan();";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("merk"),
                                    resultData.getString("model"),
                                    resultData.getInt("tahun"),
                                    resultData.getInt("harga_per_hari"),
                                    resultData.getString("status")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }
    
    public static DefaultTableModel getSearchAllDaftarKendaraan(String keyword){
        connection();
        String[] dataHeader = {"id_kendaraan","No.Plat","Merk","Model","Tahun","Harga/Hari", "Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_searchDaftarKendaraan('"+keyword+"');";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("merk"),
                                    resultData.getString("model"),
                                    resultData.getInt("tahun"),
                                    resultData.getInt("harga_per_hari"),
                                    resultData.getString("status")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllDaftarKendaraanTersedia(){
        connection();
        String[] dataHeader = {"id_kendaraan","No.Plat","Merk","Model","Tahun","Harga/Hari", "Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getDaftarKendaraanTersedia();";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("merk"),
                                    resultData.getString("model"),
                                    resultData.getInt("tahun"),
                                    resultData.getInt("harga_per_hari"),
                                    resultData.getString("status")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getSearchDaftarKendaraanTersedia(String keyword){
        connection();
        String[] dataHeader = {"id_kendaraan","No.Plat","Merk","Model","Tahun","Harga/Hari", "Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_searchDaftarKendaraanTersedia('"+keyword+"');";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("merk"),
                                    resultData.getString("model"),
                                    resultData.getInt("tahun"),
                                    resultData.getInt("harga_per_hari"),
                                    resultData.getString("status")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllPesananAnda(Integer id){
        connection();
        String[] dataHeader = {"id_customer","id_penyewaan", "id_kendaraan", "No.Plat","Model","Tanggal Sewa","Tanggal Kembali","Total Harga", "Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getPesananAnda("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_customer"),
                                    resultData.getInt("id_penyewaan"),
                                    resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("model"),
                                    resultData.getDate("tanggal_sewa"),
                                    resultData.getDate("tanggal_kembali"),
                                    resultData.getInt("total_harga"),
                                    resultData.getString("status_sewa")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllPesananAndaOnRoad(Integer id){
        connection();
        String[] dataHeader = {"id_customer","id_penyewaan", "id_kendaraan","No.Plat","Model","Tanggal Sewa","Tanggal Kembali","Total Harga", "Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getPesananAndaOnRoad("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_customer"),
                                    resultData.getInt("id_penyewaan"),
                                    resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("model"),
                                    resultData.getDate("tanggal_sewa"),
                                    resultData.getDate("tanggal_kembali"),
                                    resultData.getInt("total_harga"),
                                    resultData.getString("status_sewa")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllPesananAndaSelesai(Integer id){
        connection();
        String[] dataHeader = {"id_customer","id_penyewaan", "id_kendaraan","No.Plat","Model","Tanggal Sewa","Tanggal Kembali" ,"Total Harga","Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getPesananAndaSelesai("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_customer"),
                                    resultData.getInt("id_penyewaan"),
                                    resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("model"),
                                    resultData.getDate("tanggal_sewa"),
                                    resultData.getDate("tanggal_kembali"),
                                    resultData.getInt("total_harga"),
                                    resultData.getString("status_sewa")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllPesananAndaBelumBayar(Integer id){
        connection();
        String[] dataHeader = {"id_customer","id_penyewaan", "id_kendaraan","No.Plat","Model","Tanggal Sewa","Tanggal Kembali","Total Harga", "Status"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getPesananAndaBelumBayar("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_customer"),
                                    resultData.getInt("id_penyewaan"),
                                    resultData.getInt("id_kendaraan"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("model"),
                                    resultData.getDate("tanggal_sewa"),
                                    resultData.getDate("tanggal_kembali"),
                                    resultData.getInt("total_harga"),
                                    resultData.getString("status_sewa")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllRiwayatPesanan(Integer id){
        connection();
        String[] dataHeader = {"id_customer","No.Plat","Model","Tanggal Sewa","Tanggal Kembali","Total Harga","Paket", "Metode Pembayaran"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getRiwayatPesanan("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_customer"),
                                    resultData.getString("nomor_plat"),
                                    resultData.getString("model"),
                                    resultData.getDate("tanggal_sewa"),
                                    resultData.getDate("tanggal_kembali"),
                                    resultData.getInt("total_harga"),
                                    resultData.getString("paket"),
                                    resultData.getString("metode_pembayaran")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllDaftarPelanggan(){
        connection();
        String[] dataHeader = {"id","Nama","Email","Nomor Telp","Total Sewa"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getDaftarPelanggan();";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_customer"),
                                    resultData.getString("nama"),
                                    resultData.getString("email"),
                                    resultData.getString("nomor_telp"),
                                    resultData.getInt("total_sewa")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getSearchAllDaftarPelanggan(String keyword){
        connection();
        String[] dataHeader = {"id","Nama","Email","Nomor Telp","Total Sewa"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_searchDaftarPelanggan('"+keyword+"');";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_customer"),
                                    resultData.getString("nama"),
                                    resultData.getString("email"),
                                    resultData.getString("nomor_telp"),
                                    resultData.getInt("total_sewa")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllRiwayatTransaksi(){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getRiwayatTransaksi();";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getSearchAllRiwayatTransaksi(String keyword){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_searchRiwayatTransaksi('"+keyword+"');";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllRiwayatTransaksiBelumBayar(){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getRiwayatTransaksiBelumBayar();";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getSearchAllRiwayatTransaksiBelumBayar(String keyword){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_searchRiwayatTransaksiBelumBayar('"+keyword+"');";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllRiwayatTransaksiOnRoad(){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getRiwayatTransaksiOnRoad();";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getSearchAllRiwayatTransaksiOnRoad(String keyword){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_searchRiwayatTransaksiOnRoad('"+keyword+"');";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getAllRiwayatTransaksiSelesai(){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getRiwayatTransaksiSelesai();";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static DefaultTableModel getSearchAllRiwayatTransaksiSelesai(String keyword){
        connection();
        String[] dataHeader = {"id Penyewaan","Nama","Tanggal Sewa","Tanggal Kembali","Status Sewa", "Model", "Total Harga"};
        DefaultTableModel tm = new DefaultTableModel(null,dataHeader);
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_searchRiwayatTransaksiSelesai('"+keyword+"');";
            ResultSet resultData = statement.executeQuery(query);
            while (resultData.next()) {
                Object[] rowData = {resultData.getInt("id_penyewaan"),
                                    resultData.getString("nama"),
                                    resultData.getString("tanggal_sewa"),
                                    resultData.getString("tanggal_kembali"),
                                    resultData.getString("status_sewa"),
                                    resultData.getString("model"),
                                    resultData.getInt("total_harga")};
                tm.addRow(rowData);
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tm;
    }

    public static int getAllKendaraanTersedia(){
        connection();
        int jumlah = 0;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getJumlahKendaraanTersedia();";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            jumlah = resultData.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jumlah;
    }

    public static int getAllKendaraanTersewa(){
        connection();
        int jumlah = 0;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getJumlahKendaraanTersewa();";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            jumlah = resultData.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jumlah;
    }

    public static int getAllCustomerOnRoad(){
        connection();
        int jumlah = 0;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getJumlahCustomerAktif();";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            jumlah = resultData.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jumlah;
    }

    public static int getIdPenyewaan(Integer idCustomer, int idKendaraan, java.util.Date tanggalSewa, java.util.Date tanggalKembali, String paket) {
    connection();
    int idPenyewaan = 0;

    try {
        statement = koneksi.createStatement();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String formattedTanggalSewa = sdf.format(tanggalSewa);
        String formattedTanggalKembali = sdf.format(tanggalKembali);

        String query = "CALL proc_getIdPenyewaan (" + idCustomer + ", " + idKendaraan + ", '" + formattedTanggalSewa + "', '" + formattedTanggalKembali + "', '" + paket + "');";
        ResultSet resultData = statement.executeQuery(query);

        if (resultData.next()) {
            idPenyewaan = resultData.getInt("id_penyewaan");
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    return idPenyewaan;
}

    public static void registerCustomer(String nama, String email, String noTelp, String password){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_InsertCustomer('"+nama+"', '"+email+"', '"+noTelp+"', '"+password+"');";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void formPenyewaanKendaraan(int idCustomer, int idKendaraan, java.util.Date tanggalSewa, java.util.Date tanggalKembali, String paket, int totalBiaya){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_InsertPenyewaan("+idCustomer+", "+idKendaraan+", '"+tanggalSewa+"', '"+tanggalKembali+"', '"+paket+"', '"+totalBiaya+"','1');";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void formPembayaran(int idPenyewaan, int totalBiaya, int jumlahBayar, String metodePembayaran){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_insertPembayaran("+idPenyewaan+", "+totalBiaya+", "+jumlahBayar+", '"+metodePembayaran+"');";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deletePesananAnda(int idPenyewaan){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_deletePesanan("+idPenyewaan+");";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteKendaraan(int idKendaraan){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_deleteKendaraan("+idKendaraan+");";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteCepetCepetan(int idCustomer, int idKendaraan){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_deletePesananCepetCepetan("+idKendaraan+", "+idCustomer+");";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deletePenyewaan(int idPenyewaan){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_deletePenyewaan("+idPenyewaan+");";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updatePesananSelesai(int idPenyewaan){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_pesananAndaSelesai("+idPenyewaan+");";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateFilterPenyewaan(int idPenyewaan){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_updateFilterPenyewaan("+idPenyewaan+");";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void tambahKendaraan(String noPlat, String merk, String model, int tahunProduksi, int harga){
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_insertKendaraan('"+noPlat+"', '"+merk+"', '"+model+"', "+tahunProduksi+", "+harga+", 'Tersedia');";
            statement.executeQuery(query);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean updateDataKendaraan(int idKendaraan, String noPlat, String merk, String model, int tahunProduksi, int harga){
        connection();
        boolean berhasil = false;
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_updateKendaraan("+idKendaraan+", '"+noPlat+"', '"+merk+"', '"+model+"', "+tahunProduksi+", "+harga+");";
            statement.executeQuery(query);
            berhasil = true;
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            berhasil = false;
            e.printStackTrace();
        }
        return berhasil;
    }
    
    public static boolean updateDataCustomer(Integer idCustomer ,String nama, String email, String noTelp){
        connection();
        boolean berhasil = false;
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_updateCustomer("+idCustomer+", '"+nama+"', '"+email+"', '"+noTelp+"');";
            statement.executeQuery(query);
            berhasil = true;
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            berhasil = false;
            e.printStackTrace();
        }
        return berhasil;
    }

    public static boolean verifyAkunCustomerNotTerdaftar(String email, String password){
        connection();
        boolean tersedia = false;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_checkCustomerLogin('"+email+"', '"+password+"');";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            if (resultData.getInt(1)==0) {
                tersedia = true;
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tersedia;
    }

    public static boolean verifyAkunCustomerTerdaftar(String email, String password){
        connection();
        boolean tersedia = false;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_checkCustomerLogin('"+email+"', '"+password+"');";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            if (resultData.getInt(1)==1) {
                tersedia = true;
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tersedia;
    }

    public static boolean verifyAkunAdmin(String email, String password){
        connection();
        boolean tersedia = false;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_checkAdminLogin('"+email+"', '"+password+"');";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            if (resultData.getInt(1)==1) {
                tersedia = true;
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tersedia;
    }

    public static boolean verifyPesanan(int idCustomer, int idKendaraan, java.util.Date tanggalSewa, java.util.Date tanggalKembali, String paket){
        connection();
        boolean sudahAda = false;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_verifyPenyewaan('"+idCustomer+"', '"+idKendaraan+"', '"+tanggalSewa+"', '"+tanggalKembali+"', '"+paket+"', '1');";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            if (resultData.getInt(1)==1) {
                sudahAda = true;
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return sudahAda;
    }

    public static boolean verifyTambahKendaraan(String noPlat){
        connection();
        boolean sudahAda = false;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_verifyTambahKendaraan('"+noPlat+"');";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            if (resultData.getInt(1)==1) {
                sudahAda = true;
            }
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return sudahAda;
    }

    public static Integer getIdAdmin( String email, String password ){
        connection();
        int id = 0;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getAdminIdByEmailPassword('"+email+"', '"+password+"');";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            id = resultData.getInt(1);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return id;
    }

    public static Integer getIdCustomer( String email, String password ){
        connection();
        int id = 0;

        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getCustomerIdByEmailPassword('"+email+"', '"+password+"');";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            id = resultData.getInt(1);
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return id;
    }

    public static String getNamaCustomer(Integer id){
        String namaCustomer = null;
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getCustomerNameById("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            namaCustomer = resultData.getString("nama");
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return namaCustomer;
    }

    public static String getNoTelp(Integer id){
        String namaCustomer = null;
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getCustomerNoTelpById("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            namaCustomer = resultData.getString("nomor_telp");
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return namaCustomer;
    }

    public static String getEmail(Integer id){
        String namaCustomer = null;
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getCustomerEmailById("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            namaCustomer = resultData.getString("email");
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return namaCustomer;
    }
    
    public static String getNamaAdmin(Integer id){
        String namaAdmin = null;
        connection();
        try {
            statement = koneksi.createStatement();
            String query = "CALL proc_getAdminEmailById("+id+");";
            ResultSet resultData = statement.executeQuery(query);
            resultData.next();
            namaAdmin = resultData.getString("email");
            statement.close();
            koneksi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return namaAdmin;
    }
}
