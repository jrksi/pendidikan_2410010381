package frame;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;

// Pembantu untuk menampilkan data di JTable supaya TIDAK TERPOTONG.
//
// JTable biasa memotong teks panjang jadi "Berisikan Pasal tent...".
// Di sini setiap sel digambar memakai JTextArea yang membungkus teks
// (pindah baris otomatis), lalu tinggi tiap baris dihitung ulang sesuai
// isi teksnya. Lebar kolom dibagi menurut bobot dan ikut menyesuaikan
// saat jendela diperbesar atau diperkecil.
//
// Cara pakai:
//     TabelUtil.tampil(jTable1, crud.tampilKitab(), 1, 3);
// Angka 1 dan 3 adalah bobot lebar kolom (kolom ke-2 tiga kali lebih lebar).
public class TabelUtil {

    private static final String KUNCI_BOBOT = "tabelUtil.bobot";
    private static final String KUNCI_SIAP = "tabelUtil.siap";

    private TabelUtil() {
    }

// =========================== TAMPIL DATA ==========================
// ==================================================================

    public static void tampil(JTable tabel, DefaultTableModel model, double... bobot) {
        siapkan(tabel);
        tabel.putClientProperty(KUNCI_BOBOT, bobot);
        tabel.setModel(model);
        atur(tabel);
    }

// ============================ PERSIAPAN ===========================
// ==================================================================
// Dijalankan satu kali untuk tiap tabel.

    private static void siapkan(final JTable tabel) {
        if (tabel.getClientProperty(KUNCI_SIAP) != null) {
            return;
        }
        tabel.putClientProperty(KUNCI_SIAP, Boolean.TRUE);

        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);   // lebar kolom diatur sendiri di atur()
        tabel.setDefaultRenderer(Object.class, new RendererTeks());
        tabel.setDefaultEditor(Object.class, null);        // sel tidak bisa diketik
        tabel.setFillsViewportHeight(true);
        tabel.setGridColor(new Color(0xCCCCCC));
        tabel.setShowGrid(true);
        tabel.getTableHeader().setReorderingAllowed(false);
        tabel.getTableHeader().setResizingAllowed(false);

        // Hitung ulang lebar kolom dan tinggi baris kalau area tabel berubah ukuran
        // (jendela diubah ukurannya, atau tab baru pertama kali ditampilkan).
        if (tabel.getParent() instanceof JViewport) {
            tabel.getParent().addComponentListener(new ComponentAdapter() {
                private boolean menunggu = false;

                @Override
                public void componentResized(ComponentEvent e) {
                    if (menunggu) {
                        return;
                    }
                    menunggu = true;
                    SwingUtilities.invokeLater(() -> {
                        menunggu = false;
                        atur(tabel);
                    });
                }
            });
        }
    }

// ======================= LEBAR DAN TINGGI =========================
// ==================================================================

    private static void atur(JTable tabel) {
        Container induk = tabel.getParent();
        int lebarTersedia = (induk instanceof JViewport) ? induk.getWidth() : tabel.getWidth();
        TableColumnModel kolom = tabel.getColumnModel();
        int jumlah = kolom.getColumnCount();
        if (jumlah == 0 || lebarTersedia <= 0) {
            return;   // tab belum tampil, akan dihitung lagi saat tampil
        }
        lebarTersedia = Math.max(lebarTersedia, 300);

        double[] bobot = (double[]) tabel.getClientProperty(KUNCI_BOBOT);
        double total = 0;
        for (int i = 0; i < jumlah; i++) {
            total += bobotKe(bobot, i);
        }

        int sisa = lebarTersedia;
        for (int i = 0; i < jumlah; i++) {
            int lebar = (i == jumlah - 1)
                    ? sisa
                    : (int) Math.round(lebarTersedia * bobotKe(bobot, i) / total);
            kolom.getColumn(i).setPreferredWidth(lebar);
            kolom.getColumn(i).setWidth(lebar);
            sisa -= lebar;
        }

        sesuaikanTinggiBaris(tabel);
    }

    private static double bobotKe(double[] bobot, int i) {
        return (bobot != null && i < bobot.length && bobot[i] > 0) ? bobot[i] : 1;
    }

    private static void sesuaikanTinggiBaris(JTable tabel) {
        int tinggiDasar = tabel.getRowHeight();
        for (int baris = 0; baris < tabel.getRowCount(); baris++) {
            int tinggi = tinggiDasar;
            for (int kol = 0; kol < tabel.getColumnCount(); kol++) {
                Component sel = tabel.prepareRenderer(tabel.getCellRenderer(baris, kol), baris, kol);
                sel.setSize(tabel.getColumnModel().getColumn(kol).getWidth(), Short.MAX_VALUE);
                tinggi = Math.max(tinggi, sel.getPreferredSize().height);
            }
            if (tabel.getRowHeight(baris) != tinggi) {
                tabel.setRowHeight(baris, tinggi);
            }
        }
    }

// ============================ RENDERER ============================
// ==================================================================
// Menggambar isi sel sebagai teks yang membungkus (word wrap).

    private static class RendererTeks extends JTextArea implements TableCellRenderer {

        RendererTeks() {
            setLineWrap(true);
            setWrapStyleWord(true);
            setOpaque(true);
            setBorder(new EmptyBorder(4, 6, 4, 6));
        }

        @Override
        public Component getTableCellRendererComponent(JTable tabel, Object nilai,
                boolean dipilih, boolean fokus, int baris, int kolom) {
            setText(nilai == null ? "" : nilai.toString());
            setFont(tabel.getFont());
            if (dipilih) {
                setForeground(salin(tabel.getSelectionForeground()));
                setBackground(salin(tabel.getSelectionBackground()));
            } else {
                Color latar = tabel.getBackground();
                if (baris % 2 == 1) {
                    Color selang = UIManager.getColor("Table.alternateRowColor");
                    if (selang != null) {
                        latar = selang;
                    }
                }
                setForeground(salin(tabel.getForeground()));
                setBackground(salin(latar));
            }
            return this;
        }

        // Nimbus mengabaikan warna bertipe UIResource, jadi dibuat salinan biasa.
        private static Color salin(Color warna) {
            return new Color(warna.getRGB());
        }
    }
}
