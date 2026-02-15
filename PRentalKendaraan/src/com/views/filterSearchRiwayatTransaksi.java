package com.views;

import javax.swing.table.DefaultTableModel;

import com.program.model;

public class filterSearchRiwayatTransaksi {
    static String filter    = "semua";
    static String keyword   = "";

    static DefaultTableModel search(){
        DefaultTableModel tm = new DefaultTableModel();
        if (filter.equalsIgnoreCase("semua")) {
            tm = model.getSearchAllRiwayatTransaksi(keyword);
        }else if (filter.equalsIgnoreCase("belum bayar")) {
            tm = model.getSearchAllRiwayatTransaksiBelumBayar(keyword);
        }else if (filter.equalsIgnoreCase("on road")) {
            tm = model.getSearchAllRiwayatTransaksiOnRoad(keyword);
        }else if (filter.equalsIgnoreCase("selesai")) {
            tm = model.getSearchAllRiwayatTransaksiSelesai(keyword);
        }
        return tm;
    }
}
