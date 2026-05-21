package Model.Mahasiswa;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelTable extends AbstractTableModel {
    
    List<ModelBuku> daftarBuku;
    
    String kolom[] = {"ID", "Judul", "Penulis", "Tahun", "Alur", "Bahasa", "Orisinalitas", "Rating"};
    
    public ModelTable(List<ModelBuku> daftarBuku) {
        this.daftarBuku = daftarBuku;
    }

    @Override
    public int getRowCount() {
        return daftarBuku.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return daftarBuku.get(rowIndex).getId();
            case 1:
                return daftarBuku.get(rowIndex).getJudul();
            case 2:
                return daftarBuku.get(rowIndex).getPenulis();
            case 3:
                return daftarBuku.get(rowIndex).getTahun_terbit();
            case 4:
                return daftarBuku.get(rowIndex).getAlur_cerita();
            case 5:
                return daftarBuku.get(rowIndex).getGaya_bahasa();
            case 6:
                return daftarBuku.get(rowIndex).getOrisinalitas();
            case 7:
                return daftarBuku.get(rowIndex).getRating();
            default:
                return null;
        }
    }
    
    @Override
    public String getColumnName(int columnIndex) {
        return kolom[columnIndex];
    }
}
