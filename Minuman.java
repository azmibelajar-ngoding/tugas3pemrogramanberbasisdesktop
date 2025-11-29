class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = "Dingin";
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    void tampilMenu() {
        System.out.println("NAMA: " + getNama());
        System.out.println("HARGA: Rp" + String.format("%.0f", getHarga()));
        System.out.println("KATEGORI: " + getKategori() + " (" + jenisMinuman + ")");
    }
}