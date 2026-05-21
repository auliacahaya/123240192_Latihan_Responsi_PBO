package Model.Mahasiswa;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOBuku implements InterfaceDAOBuku {

    @Override
    public void insert(ModelBuku buku) {
        try {
            String query = "INSERT INTO buku (judul, penulis, tahun_terbit, alur_cerita, gaya_bahasa, orisinalitas, rating) VALUES (?, ?, ?, ?, ?, ?, ?);";
            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, buku.getJudul());
            statement.setString(2, buku.getPenulis());
            statement.setInt(3, buku.getTahun_terbit());
            statement.setDouble(4, buku.getAlur_cerita());
            statement.setDouble(5, buku.getGaya_bahasa());
            statement.setDouble(6, buku.getOrisinalitas());
            statement.setDouble(7, buku.getRating());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Input Failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void update(ModelBuku buku) {
        try {
            String query = "UPDATE buku SET judul=?, penulis=?, tahun_terbit=?, alur_cerita=?, gaya_bahasa=?, orisinalitas=?, rating=? WHERE id=?;";
            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, buku.getJudul());
            statement.setString(2, buku.getPenulis());
            statement.setInt(3, buku.getTahun_terbit());
            statement.setDouble(4, buku.getAlur_cerita());
            statement.setDouble(5, buku.getGaya_bahasa());
            statement.setDouble(6, buku.getOrisinalitas());
            statement.setDouble(7, buku.getRating());
            statement.setInt(8, buku.getId());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Update Failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM buku WHERE id=?;";
            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Delete Failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public List<ModelBuku> getAll() {
        List<ModelBuku> listBuku = null;

        try {
            listBuku = new ArrayList<>();
            Statement statement = Connector.Connect().createStatement();
            String query = "SELECT * FROM buku;";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                ModelBuku buku = new ModelBuku();
                buku.setId(resultSet.getInt("id"));
                buku.setJudul(resultSet.getString("judul"));
                buku.setPenulis(resultSet.getString("penulis"));
                buku.setTahun_terbit(resultSet.getInt("tahun_terbit"));
                buku.setAlur_cerita(resultSet.getDouble("alur_cerita"));
                buku.setGaya_bahasa(resultSet.getDouble("gaya_bahasa"));
                buku.setOrisinalitas(resultSet.getDouble("orisinalitas"));
                buku.setRating(resultSet.getDouble("rating"));
                listBuku.add(buku);
            }

            statement.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return listBuku;
    }
}
