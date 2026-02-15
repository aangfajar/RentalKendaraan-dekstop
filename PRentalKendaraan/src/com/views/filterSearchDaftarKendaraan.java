package com.views;

import javax.swing.table.DefaultTableModel;

import com.program.model;

public class filterSearchDaftarKendaraan {
    static String filter    = "semua";
    static String keyword   = "";

    static DefaultTableModel search(){
        DefaultTableModel tm = new DefaultTableModel();
        if (filter.equalsIgnoreCase("semua")) {
            tm = model.getSearchAllDaftarKendaraan(keyword);
        }else if (filter.equalsIgnoreCase("tersedia")) {
            tm = model.getSearchDaftarKendaraanTersedia(keyword);
        }
        return tm;
    }
}
