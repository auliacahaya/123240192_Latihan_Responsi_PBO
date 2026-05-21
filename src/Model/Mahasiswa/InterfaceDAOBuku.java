package Model.Mahasiswa;

import java.util.List;

public interface InterfaceDAOBuku {
    public void insert(ModelBuku buku);
    public void update(ModelBuku buku);
    public void delete(int id);
    public List<ModelBuku> getAll();
}
