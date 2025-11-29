import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

class Pesanan {
    private final List<MenuItem> itemPesanan;
    private double totalBiaya;
    private final LocalDateTime waktuPesan;

    public Pesanan() {
        this.itemPesanan = new ArrayList<>();
        this.totalBiaya = 0.0;
        this.waktuPesan = LocalDateTime.now();
    }

    public void tambahItem(MenuItem item) {
        itemPesanan.add(item);
    }

    public boolean isPesananKosong() {
    return itemPesanan.isEmpty();
}

    public double hitungTotalBiaya() {
        double subtotal = 0.0;
        double diskonTotal = 0.0;

        for (MenuItem item : itemPesanan) {
            if (item instanceof Diskon d && d != null) {
                diskonTotal += d.getDiskon();
            } else {
                subtotal += item.getHarga();
            }
        }

        totalBiaya = subtotal * (1.0 - diskonTotal);
        return totalBiaya;
    }

    public void tampilkanStruk() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedWaktu = waktuPesan.format(formatter);
        System.out.println("\n=== STRUK PESANAN ===");
        System.out.println("Waktu: " + formattedWaktu);
        double subtotal = 0.0;
        double diskonTotal = 0.0;

        System.out.println("-------------------------------------");
        for (MenuItem item : itemPesanan) {
            if (item instanceof Diskon d && d != null) {
                System.out.println("Diskon: " + d.getNama() + " (" + (int)(d.getDiskon() * 100) + "%)");
                diskonTotal += d.getDiskon();
            } else {
                System.out.println(item.getNama() + "\t\tRp" + String.format("%.0f", item.getHarga()));
                subtotal += item.getHarga();
            }
        }
        System.out.println("-------------------------------------");
        System.out.println("Subtotal:\t\tRp" + String.format("%.0f", subtotal));
        System.out.println("Total Diskon:\t\t" + (int)(diskonTotal * 100) + "%");
        hitungTotalBiaya();
        System.out.println("TOTAL BAYAR:\t\tRp" + String.format("%.0f", totalBiaya));
        System.out.println("=====================================");
    }

    public void simpanStruk() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        String namaFileStruk = "struk_" + waktuPesan.format(formatter) + ".txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFileStruk))) {
            writer.println("=== STRUK PESANAN ===");
            writer.println("Waktu: " + waktuPesan.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
            writer.println("-------------------------------------");
            double subtotal = 0.0;
            double diskonTotal = 0.0;
            for (MenuItem item : itemPesanan) {
                if (item instanceof Diskon d && d != null) {
                    writer.println("Diskon: " + d.getNama() + " (" + (int)(d.getDiskon() * 100) + "%)");
                    diskonTotal += d.getDiskon();
                } else {
                    writer.println(item.getNama() + "\t\tRp" + String.format("%.0f", item.getHarga()));
                    subtotal += item.getHarga();
                }
            }
            writer.println("-------------------------------------");
            writer.println("Subtotal:\t\tRp" + String.format("%.0f", subtotal));
            writer.println("Total Diskon:\t\t" + (int)(diskonTotal * 100) + "%");
            hitungTotalBiaya();
            writer.println("TOTAL BAYAR:\t\tRp" + String.format("%.0f", totalBiaya));
            writer.println("=====================================");
            System.out.println("Struk pesanan telah disimpan ke file: " + namaFileStruk);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan struk ke file: " + e.getMessage());
        }
    }
}