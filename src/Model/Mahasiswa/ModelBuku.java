package Model.Mahasiswa;

public class ModelBuku {
    private Integer id;
    private String judul;
    private String penulis;
    private Integer tahun_terbit;
    private Double alur_cerita;
    private Double gaya_bahasa;
    private Double orisinalitas;
    private Double rating;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public Integer getTahun_terbit() {
        return tahun_terbit;
    }

    public void setTahun_terbit(Integer tahun_terbit) {
        this.tahun_terbit = tahun_terbit;
    }

    public Double getAlur_cerita() {
        return alur_cerita;
    }

    public void setAlur_cerita(Double alur_cerita) {
        this.alur_cerita = alur_cerita;
        this.rating = calculateRating();
    }

    public Double getGaya_bahasa() {
        return gaya_bahasa;
    }

    public void setGaya_bahasa(Double gaya_bahasa) {
        this.gaya_bahasa = gaya_bahasa;
        this.rating = calculateRating();
    }

    public Double getOrisinalitas() {
        return orisinalitas;
    }

    public void setOrisinalitas(Double orisinalitas) {
        this.orisinalitas = orisinalitas;
        this.rating = calculateRating();
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    private Double calculateRating() {
        if (this.alur_cerita == null || this.gaya_bahasa == null || this.orisinalitas == null) {
            return 0.0;
        }
        return (this.alur_cerita + this.gaya_bahasa + this.orisinalitas) / 3.0;
    }
}
