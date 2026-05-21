package Controller;

import Model.Mahasiswa.*;
import View.Mahasiswa.*;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerBuku {

    ViewData halamanTable;
    InterfaceDAOBuku daoBuku;
    List<ModelBuku> daftarBuku;

    public ControllerBuku(ViewData halamanTable) {
        this.halamanTable = halamanTable;
        this.daoBuku = new DAOBuku();
    }

    public void showAllBuku() {
        daftarBuku = daoBuku.getAll();
        ModelTable table = new ModelTable(daftarBuku);
        halamanTable.getTableBuku().setModel(table);
    }

    public void insertBuku() {
        try {
            ModelBuku bukuBaru = new ModelBuku();

            String judul = halamanTable.getInputJudul();
            String penulis = halamanTable.getInputPenulis();
            String tahun = halamanTable.getInputTahun();
            String alur = halamanTable.getInputAlur();
            String bahasa = halamanTable.getInputBahasa();
            String orisinalitas = halamanTable.getInputOrisinalitas();

            if (judul.isEmpty() || penulis.isEmpty() || tahun.isEmpty() || 
                alur.isEmpty() || bahasa.isEmpty() || orisinalitas.isEmpty()) {
                throw new Exception("Semua field harus diisi!");
            }

            double alurVal = Double.parseDouble(alur);
            double bahasaVal = Double.parseDouble(bahasa);
            double orisinalitasVal = Double.parseDouble(orisinalitas);

            if (alurVal < 0 || alurVal > 5 || bahasaVal < 0 || bahasaVal > 5 || 
                orisinalitasVal < 0 || orisinalitasVal > 5) {
                throw new Exception("Nilai skor harus antara 0.0 - 5.0");
            }

            bukuBaru.setJudul(judul);
            bukuBaru.setPenulis(penulis);
            bukuBaru.setTahun_terbit(Integer.parseInt(tahun));
            bukuBaru.setAlur_cerita(alurVal);
            bukuBaru.setGaya_bahasa(bahasaVal);
            bukuBaru.setOrisinalitas(orisinalitasVal);

            daoBuku.insert(bukuBaru);

            JOptionPane.showMessageDialog(null, "Data Buku Berhasil Ditambahkan");
            halamanTable.clearInputFields();
            showAllBuku();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Format angka tidak valid");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void updateBuku() {
        try {
            ModelBuku bukuYangMauDiedit = new ModelBuku();

            Integer id = (int) halamanTable.getTableBuku().getValueAt(halamanTable.getTableBuku().getSelectedRow(), 0);
            String judul = halamanTable.getInputJudul();
            String penulis = halamanTable.getInputPenulis();
            String tahun = halamanTable.getInputTahun();
            String alur = halamanTable.getInputAlur();
            String bahasa = halamanTable.getInputBahasa();
            String orisinalitas = halamanTable.getInputOrisinalitas();

            if (judul.isEmpty() || penulis.isEmpty() || tahun.isEmpty() || 
                alur.isEmpty() || bahasa.isEmpty() || orisinalitas.isEmpty()) {
                throw new Exception("Semua field harus diisi!");
            }

            double alurVal = Double.parseDouble(alur);
            double bahasaVal = Double.parseDouble(bahasa);
            double orisinalitasVal = Double.parseDouble(orisinalitas);

            if (alurVal < 0 || alurVal > 5 || bahasaVal < 0 || bahasaVal > 5 || 
                orisinalitasVal < 0 || orisinalitasVal > 5) {
                throw new Exception("Nilai skor harus antara 0.0 - 5.0");
            }

            bukuYangMauDiedit.setId(id);
            bukuYangMauDiedit.setJudul(judul);
            bukuYangMauDiedit.setPenulis(penulis);
            bukuYangMauDiedit.setTahun_terbit(Integer.parseInt(tahun));
            bukuYangMauDiedit.setAlur_cerita(alurVal);
            bukuYangMauDiedit.setGaya_bahasa(bahasaVal);
            bukuYangMauDiedit.setOrisinalitas(orisinalitasVal);

            daoBuku.update(bukuYangMauDiedit);

            JOptionPane.showMessageDialog(null, "Data Buku Berhasil Diubah");
            halamanTable.clearInputFields();
            showAllBuku();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Format angka tidak valid");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void deleteBuku(Integer baris) {
        Integer id = (int) halamanTable.getTableBuku().getValueAt(baris, 0);
        String judul = halamanTable.getTableBuku().getValueAt(baris, 1).toString();

        int input = JOptionPane.showConfirmDialog(
                null,
                "Hapus buku \"" + judul + "\"?",
                "Hapus Buku",
                JOptionPane.YES_NO_OPTION
        );

        if (input == 0) {
            daoBuku.delete(id);
            JOptionPane.showMessageDialog(null, "Data Buku Berhasil Dihapus");
            showAllBuku();
        }
    }
}
