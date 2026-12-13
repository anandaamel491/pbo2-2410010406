* Nama :[Ananda Amalia Putri]
* NPM   : [2410010406]
package id.ac.uniska.pbo2.uts;

import java.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class BarangTableModel extends AbstractTableModel {
    private final List<Barang> listBarang = new ArrayList<>();
    private final String[] columnNames = {"Nama Barang", "Kategori", "Harga", "Jumlah", "Subtotal"};

    public void tambahBarang(Barang barang) {
        listBarang.add(barang);
        fireTableRowsInserted(listBarang.size() - 1, listBarang.size() - 1);
    }

    public boolean isBarangExist(String nama) {
        for (Barang b : listBarang) {
            if (b.getNamaBarang().equalsIgnoreCase(nama.trim())) {
                return true;
            }
        }
        return false;
    }

    public int getTotal() {
        int total = 0;
        for (Barang b : listBarang) {
            total += b.getSubtotal();
        }
        return total;
    }

    public int getDiskon() {
        int total = getTotal();
        if (total >= 100000) {
            return (int) (total * 0.10);
        }
        return 0;
    }

    public int getBayar() {
        return getTotal() - getDiskon();
    }

    @override
    public int getRowCount() {
        return listBarang.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang b = listBarang.get(rowIndex);
        switch (columnIndex) {
            - case 0: return b.getNamaBarang();
            - case 1: return b.getKategori();
            - case 2: return "Rp" + String.format("%,d", b.getHarga()).replace(',', '.');
            - case 3: return b.getJumlah();
            - case 4: return "Rp" + String.format("%,d", b.getSubtotal()).replace(',', '.');
            - default: return null;
        }
    }
} 
    
