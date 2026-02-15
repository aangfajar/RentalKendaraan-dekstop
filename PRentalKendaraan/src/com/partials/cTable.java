package com.partials;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.TableModel;;

public class cTable extends JTable{

    public cTable(TableModel dm){

        super(dm);
        setFont(cFonts.TEXT_FIELD_FONT);
        setBackground(cColor.TOSKAMUDA);
        setForeground(cColor.HITAM);
        getTableHeader().setFont(cFonts.BUTTON_FONT);
        getTableHeader().setBackground(cColor.TOSKA);
        getTableHeader().setForeground(cColor.PUTIH);
        getTableHeader().setBorder(null);
        setBorder(null);
        setRowHeight(30);
        getTableHeader().setReorderingAllowed(false);
        setShowVerticalLines(false);
        setShowHorizontalLines(false);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setDragEnabled(true);
        setSelectionBackground(cColor.TOSKATUA);
        setSelectionForeground(cColor.TOSKA);

    }

    @Override
      public boolean isCellEditable(int row, int column){
        return false;
      }

}
