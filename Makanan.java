class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = "Utama";
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    void tampilMenu() {
        System.out.println("NAMA: " + getNama());
        System.out.println("HARGA: Rp" + String.format("%.0f", getHarga()));
        System.out.println("KATEGORI: " + getKategori() + " (" + jenisMakanan + ")");
    }
}