// Menentukan package org.example agar struktur kode sesuai standar proyek Maven
package org.example;

// Mengimpor BorderLayout untuk membagi jendela utama dan kartu ke area tengah serta bawah
import java.awt.BorderLayout;
// Mengimpor Color untuk menentukan warna latar putih, sorotan biru, teks hitam, dan latar pengganti abu-abu
import java.awt.Color;
// Mengimpor Cursor agar kursor berubah menjadi ikon tangan saat diarahkan ke komponen yang bisa diklik
import java.awt.Cursor;
// Mengimpor Dimension untuk menjaga ukuran area gambar pengganti dan tinggi tombol bawah tetap konsisten
import java.awt.Dimension;
// Mengimpor Font agar label suara hewan dan tombol sapa tampil dengan gaya huruf tebal sesuai ketentuan
import java.awt.Font;
// Mengimpor GridBagLayout agar label gambar tetap terpusat di kartu tanpa terdistorsi oleh ukuran panel
import java.awt.GridBagLayout;
// Mengimpor GridLayout untuk menyusun tiga kartu hewan sejajar dalam 1 baris dan 3 kolom
import java.awt.GridLayout;
// Mengimpor Image untuk menampung hasil perubahan ukuran gambar hewan menjadi 190x190 piksel
import java.awt.Image;
// Mengimpor InputEvent untuk mengombinasikan tombol Ctrl pada pintasan keyboard menu item
import java.awt.event.InputEvent;
// Mengimpor KeyEvent untuk menentukan kode tombol mnemonic dan shortcut keyboard pada menu
import java.awt.event.KeyEvent;
// Mengimpor MouseAdapter agar cukup meng-override event mouse yang dibutuhkan tanpa menulis method kosong
import java.awt.event.MouseAdapter;
// Mengimpor MouseEvent untuk mendeteksi posisi klik kanan popup dan jenis tombol mouse yang ditekan
import java.awt.event.MouseEvent;
// Mengimpor WindowAdapter agar event penutupan jendela (tombol X) bisa dialihkan ke dialog konfirmasi
import java.awt.event.WindowAdapter;
// Mengimpor WindowEvent sebagai parameter saat sistem mengirim sinyal penutupan jendela
import java.awt.event.WindowEvent;
// Mengimpor BufferedImage untuk menampung data gambar yang dibaca dari file di folder proyek
import java.awt.image.BufferedImage;
// Mengimpor File untuk mengecek keberadaan berkas gambar hewan sebelum dibaca agar program tidak error
import java.io.File;
// Mengimpor IOException untuk menangani potensi kegagalan pembacaan file gambar secara aman
import java.io.IOException;
// Mengimpor ImageIO untuk membaca file gambar berformat JPG dari disk menjadi objek gambar Java
import javax.imageio.ImageIO;
// Mengimpor BorderFactory untuk membuat padding ruang kosong dan garis tepi biru saat gambar disorot
import javax.swing.BorderFactory;
// Mengimpor ImageIcon untuk memasang objek gambar hewan yang sudah diskalakan ke dalam JLabel
import javax.swing.ImageIcon;
// Mengimpor JButton untuk membuat tombol "Sapa Mereka!" di bagian bawah jendela
import javax.swing.JButton;
// Mengimpor JFrame sebagai kelas induk agar Soal1YVG menjadi jendela aplikasi utama
import javax.swing.JFrame;
// Mengimpor JLabel untuk menampilkan gambar hewan, teks pengganti, dan label suara di setiap kartu
import javax.swing.JLabel;
// Mengimpor JMenu untuk membuat kategori menu File dan Bantuan pada menu bar
import javax.swing.JMenu;
// Mengimpor JMenuBar untuk wadah bar menu yang dipasang di bagian atas jendela
import javax.swing.JMenuBar;
// Mengimpor JMenuItem untuk opsi aksi di dalam menu File, menu Bantuan, dan popup klik kanan
import javax.swing.JMenuItem;
// Mengimpor JOptionPane untuk menampilkan seluruh dialog pesan, petunjuk, fakta, dan konfirmasi keluar
import javax.swing.JOptionPane;
// Mengimpor JPanel untuk mengelompokkan kartu galeri dan elemen di dalam masing-masing kartu hewan
import javax.swing.JPanel;
// Mengimpor JPopupMenu untuk menghadirkan menu klik kanan cepat pada gambar hewan sebagai improvisasi
import javax.swing.JPopupMenu;
// Mengimpor KeyStroke untuk mengikat kombinasi tombol pintas ke setiap JMenuItem
import javax.swing.KeyStroke;
// Mengimpor SwingConstants untuk memusatkan posisi teks dan gambar di dalam JLabel
import javax.swing.SwingConstants;
// Mengimpor SwingUtilities untuk menjalankan GUI di Event Dispatch Thread dan memeriksa klik kiri mouse
import javax.swing.SwingUtilities;
// Mengimpor UIManager untuk menerapkan Look and Feel bawaan OS serta teks tombol konfirmasi Ya/Tidak
import javax.swing.UIManager;
// Mengimpor Border sebagai tipe data umum untuk menyimpan gaya border normal dan border hover gambar
import javax.swing.border.Border;

// Mendeklarasikan kelas utama Soal1YVG yang mewarisi JFrame agar berperan langsung sebagai jendela aplikasi
public class Soal1YVG extends JFrame {

    // Menyimpan ukuran sisi gambar 190 piksel sebagai konstanta agar konsisten dipakai di gambar dan fallback
    private static final int UKURAN_GAMBAR = 190;

    // Konstruktor ini menyiapkan seluruh konfigurasi jendela, menu bar, panel galeri, tombol bawah, dan event tutup
    public Soal1YVG() {
        // Menetapkan judul jendela "Galeri Hewan" agar identitas aplikasi sesuai dengan ketentuan soal
        setTitle("Galeri Hewan");
        // Mengatur dimensi jendela tepat 750x480 piksel supaya ketiga kartu hewan tampil proporsional
        setSize(750, 480);
        // Menempatkan posisi jendela tepat di tengah layar monitor ketika aplikasi pertama kali dijalankan
        setLocationRelativeTo(null);
        // Menonaktifkan penutupan langsung pada tombol X agar aksi keluar selalu melewati dialog konfirmasi
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Menggunakan BorderLayout dengan jarak 10 piksel antarkomponen agar galeri dan tombol bawah berjarak rapi
        setLayout(new BorderLayout(10, 10));
        // Menyamakan warna latar dasar content pane menjadi putih agar menyatu bersih dengan panel galeri
        getContentPane().setBackground(Color.WHITE);

        // Memasang ikon kustom pada jendela dari file gambar anjing sebagai improvisasi tampilan frame
        aturIkonJendela("dog.jpg");
        // Memasang menu bar berisi menu File dan Bantuan ke bagian atas jendela
        setJMenuBar(buatMenuBar());
        // Meletakkan panel galeri berisi tiga kartu hewan di bagian tengah jendela
        add(buatPanelGaleri(), BorderLayout.CENTER);
        // Meletakkan tombol "Sapa Mereka!" di bagian bawah agar otomatis membentang selebar jendela
        add(buatTombolSapa(), BorderLayout.SOUTH);

        // Menambahkan WindowAdapter agar penekanan tombol X jendela memicu dialog konfirmasi keluar
        addWindowListener(new WindowAdapter() {
            // Meng-override windowClosing untuk mencegat proses penutupan jendela oleh pengguna
            @Override
            public void windowClosing(WindowEvent e) {
                // Memanggil method konfirmasiKeluar agar perilakunya seragam dengan menu item Keluar
                konfirmasiKeluar();
            }
        });
    }

    // Method ini membaca gambar untuk dijadikan ikon jendela secara aman tanpa menimbulkan error jika file hilang
    private void aturIkonJendela(String namaFileIkon) {
        // Membuat objek File yang menunjuk ke berkas ikon di folder proyek
        File fileIkon = new File(namaFileIkon);
        // Memeriksa keberadaan berkas terlebih dahulu agar proses baca tidak gagal pada file yang tidak ada
        if (fileIkon.exists() && fileIkon.isFile()) {
            // Membungkus pembacaan gambar dalam try-catch supaya gangguan I/O tidak menghentikan aplikasi
            try {
                // Membaca berkas ikon dari disk menjadi objek BufferedImage
                BufferedImage gambarIkon = ImageIO.read(fileIkon);
                // Memastikan hasil pembacaan valid bukan null sebelum dipasang sebagai ikon jendela
                if (gambarIkon != null) {
                    // Memasang gambar tersebut sebagai ikon pada bilah judul dan taskbar jendela
                    setIconImage(gambarIkon);
                }
            } catch (IOException ex) {
                // Mengabaikan kegagalan pembacaan ikon secara aman agar jendela tetap berjalan memakai ikon bawaan
            }
        }
    }

    // Method ini membangun JMenuBar lengkap dengan menu File, menu Bantuan, shortcut keyboard, dan aksinya
    private JMenuBar buatMenuBar() {
        // Membuat instance JMenuBar tunggal yang akan dipasang pada frame utama
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu "File" untuk menampung aksi menyapa semua hewan dan keluar dari aplikasi
        JMenu menuFile = new JMenu("File");
        // Menetapkan mnemonic Alt+F sebagai improvisasi akses cepat membuka menu File lewat keyboard
        menuFile.setMnemonic(KeyEvent.VK_F);

        // Membuat item menu "Sapa Semua Hewan" sebagai pilihan pertama pada menu File
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Mengatur pintasan Ctrl+S agar pengguna bisa menyapa semua hewan tanpa membuka menu dengan mouse
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        // Menambahkan ActionListener untuk menampilkan dialog sapaan saat item ini dipilih
        itemSapaSemua.addActionListener(e -> JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!", "Message", JOptionPane.INFORMATION_MESSAGE));

        // Membuat item menu "Keluar" untuk menutup aplikasi melalui konfirmasi terlebih dahulu
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Mengatur pintasan Ctrl+Q sebagai standar cepat untuk memicu konfirmasi keluar
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        // Menghubungkan item Keluar ke method konfirmasiKeluar yang sama dengan tombol X jendela
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        // Memasukkan item "Sapa Semua Hewan" ke dalam menu File
        menuFile.add(itemSapaSemua);
        // Menambahkan garis pemisah agar opsi sapa terpisah secara visual dari opsi keluar
        menuFile.addSeparator();
        // Memasukkan item "Keluar" di bawah garis pemisah pada menu File
        menuFile.add(itemKeluar);

        // Membuat menu "Bantuan" untuk menampung petunjuk penggunaan aplikasi
        JMenu menuBantuan = new JMenu("Bantuan");
        // Menetapkan mnemonic Alt+B agar menu Bantuan dapat dibuka cepat melalui keyboard
        menuBantuan.setMnemonic(KeyEvent.VK_B);

        // Membuat item menu "Cara Interaksi" di dalam menu Bantuan
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Mengatur pintasan F1 sebagai tombol bantuan standar untuk menampilkan petunjuk
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        // Menambahkan ActionListener untuk menampilkan dialog berjudul "Petunjuk" dengan tiga poin panduan
        itemCaraInteraksi.addActionListener(e -> {
            // Menyusun tiga poin cara menggunakan aplikasi sesuai isi dialog petunjuk pada ketentuan soal
            String pesanPetunjuk = "\u2022 Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n\u2022 Klik gambar hewan untuk menyapa masing-masing hewan.\n\u2022 Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
            // Menampilkan pesan petunjuk menggunakan dialog informasi berjudul "Petunjuk"
            JOptionPane.showMessageDialog(this, pesanPetunjuk, "Petunjuk", JOptionPane.INFORMATION_MESSAGE);
        });

        // Memasukkan item "Cara Interaksi" ke dalam menu Bantuan
        menuBantuan.add(itemCaraInteraksi);

        // Menambahkan menu File sebagai menu pertama di sisi kiri menu bar
        menuBar.add(menuFile);
        // Menambahkan menu Bantuan di sebelah kanan menu File pada menu bar
        menuBar.add(menuBantuan);

        // Mengembalikan objek menu bar yang sudah lengkap untuk dipasang ke frame
        return menuBar;
    }

    // Method ini menyusun panel tengah galeri berisi tiga kartu hewan berurutan dari kiri ke kanan
    private JPanel buatPanelGaleri() {
        // Menggunakan GridLayout 1 baris 3 kolom dengan celah horizontal 20 piksel agar ketiga kartu sejajar rapi
        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 0));
        // Menetapkan latar belakang putih pada panel galeri sesuai tampilan soal
        panelGaleri.setBackground(Color.WHITE);
        // Memberi padding di setiap sisi agar kartu hewan tidak menempel ke tepi jendela
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(30, 30, 20, 30));

        // Memanggil method buatKartuHewan pertama untuk menambahkan kartu Anjing di kolom paling kiri
        panelGaleri.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Guk guk! Ayo main lempar bola bersamaku!", "Anjing dikenal setia dan punya penciuman yang sangat tajam."));
        // Memanggil method yang sama kedua kalinya untuk menambahkan kartu Kucing di kolom tengah
        panelGaleri.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow~ Jangan lupa elus kepalaku ya!", "Kucing dapat tidur hingga 12-16 jam setiap hari untuk menghemat energi."));
        // Memanggil method yang sama ketiga kalinya untuk menambahkan kartu Hamster di kolom paling kanan
        panelGaleri.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt cittt! Kamu punya kuaci buat aku nggak?", "Hamster suka menyimpan cadangan makanan di dalam kantung pipinya."));

        // Mengembalikan panel galeri yang sudah berisi ketiga kartu hewan
        return panelGaleri;
    }

    // Method tunggal yang dipanggil berulang untuk membangun satu kartu hewan lengkap dengan interaksi mouse dan popup
    private JPanel buatKartuHewan(String namaHewan, String namaFileGambar, String teksSuara, String sapaanKhusus, String faktaHewan) {
        // Membuat panel kartu dengan BorderLayout agar gambar berada di tengah dan label suara di bawahnya
        JPanel panelKartu = new JPanel(new BorderLayout(0, 12));
        // Memberi warna latar putih awal pada kartu agar menyatu dengan panel galeri
        panelKartu.setBackground(Color.WHITE);
        // Memberi ruang tepi dalam sebesar 8 piksel agar efek sorotan warna latar kartu terlihat rapi
        panelKartu.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Menyiapkan border transparan 3 piksel agar pergantian ke border biru saat hover tidak menggeser posisi gambar
        Border borderNormal = BorderFactory.createEmptyBorder(3, 3, 3, 3);
        // Menyiapkan border garis biru setebal 3 piksel untuk menyorot gambar saat kursor masuk
        Border borderHover = BorderFactory.createLineBorder(new Color(0, 120, 215), 3);
        // Menyiapkan warna biru sangat lembut untuk efek hover tambahan pada latar belakang kartu
        Color warnaHoverKartu = new Color(242, 248, 255);

        // Membuat JLabel sebagai wadah untuk menampilkan gambar hewan atau teks pengganti jika file hilang
        JLabel labelGambar = new JLabel();
        // Memusatkan konten label secara horizontal agar gambar atau teks pengganti berada di tengah
        labelGambar.setHorizontalAlignment(SwingConstants.CENTER);
        // Memusatkan konten label secara vertikal agar tampilan seimbang
        labelGambar.setVerticalAlignment(SwingConstants.CENTER);
        // Memasang border normal terlebih dahulu sebelum terjadi interaksi hover
        labelGambar.setBorder(borderNormal);
        // Mengubah kursor menjadi bentuk tangan di atas gambar sebagai tanda bahwa gambar dapat diklik
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Memberi tooltip petunjuk agar pengguna mengetahui fungsi klik kiri dan klik kanan pada gambar
        labelGambar.setToolTipText("Klik kiri untuk menyapa " + namaHewan + " | Klik kanan untuk menu cepat");

        // Menyiapkan penanda status pemuatan gambar untuk menentukan apakah teks pengganti perlu ditampilkan
        boolean gambarBerhasilDimuat = false;
        // Membuat referensi File yang menunjuk ke gambar hewan di dalam folder proyek
        File fileGambar = new File(namaFileGambar);
        // Memeriksa apakah file gambar benar-benar ada sebelum dibaca agar tidak memicu error
        if (fileGambar.exists() && fileGambar.isFile()) {
            // Membungkus pembacaan gambar dalam try-catch agar file rusak tetap ditangani tanpa crash
            try {
                // Membaca seluruh isi gambar asli dari file untuk selanjutnya diubah ukurannya
                BufferedImage gambarAsli = ImageIO.read(fileGambar);
                // Memastikan data gambar berhasil didekode sebelum dilakukan penskalaan
                if (gambarAsli != null) {
                    // Mengubah ukuran gambar penuh menjadi 190x190 piksel secara halus tanpa memotong gambar
                    Image gambarTerukur = gambarAsli.getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
                    // Memasang hasil penskalaan gambar ke labelGambar sebagai ImageIcon
                    labelGambar.setIcon(new ImageIcon(gambarTerukur));
                    // Menandai bahwa gambar berhasil dimuat sehingga tampilan pengganti tidak perlu diaktifkan
                    gambarBerhasilDimuat = true;
                }
            } catch (IOException ex) {
                // Membiarkan penanda tetap false bila file gagal dibaca supaya teks pengganti langsung ditampilkan
            }
        }

        // Menjalankan tampilan pengganti jika file gambar tidak ditemukan atau gagal dimuat
        if (!gambarBerhasilDimuat) {
            // Mengatur teks pengganti [nama file tidak ditemukan] dengan pembungkus HTML agar teks tidak terpotong
            labelGambar.setText("<html><center>[" + namaFileGambar + " tidak ditemukan]</center></html>");
            // Mengaktifkan sifat opaque agar warna latar belakang abu-abu pada label dapat terlihat
            labelGambar.setOpaque(true);
            // Memberi latar abu-abu sesuai ketentuan soal saat berkas gambar tidak tersedia
            labelGambar.setBackground(Color.LIGHT_GRAY);
            // Menentukan dimensi kotak pengganti 196x196 piksel agar setara dengan gambar 190x190 ditambah border 3 piksel
            Dimension ukuranFallback = new Dimension(UKURAN_GAMBAR + 6, UKURAN_GAMBAR + 6);
            // Mengatur ukuran preferensi kotak pengganti supaya selaras dengan kartu lainnya
            labelGambar.setPreferredSize(ukuranFallback);
            // Mengunci ukuran minimum kotak pengganti agar tidak menyusut di dalam GridBagLayout
            labelGambar.setMinimumSize(ukuranFallback);
        }

        // Membungkus labelGambar dalam panel GridBagLayout agar ukuran 190x190 tetap terjaga dan terpusat
        JPanel panelWadahGambar = new JPanel(new GridBagLayout());
        // Membuat panel pembungkus transparan agar perubahan warna latar hover pada panelKartu tampak menyatu
        panelWadahGambar.setOpaque(false);
        // Menambahkan labelGambar ke dalam panel pembungkus di posisi tengah
        panelWadahGambar.add(labelGambar);

        // Membuat label teks suara hewan di bawah gambar dengan perataan tengah
        JLabel labelSuara = new JLabel(teksSuara, SwingConstants.CENTER);
        // Menerapkan huruf tebal pada teks suara agar jelas terbaca sesuai ketentuan soal
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        // Menetapkan warna awal teks suara menjadi hitam sebelum disorot kursor
        labelSuara.setForeground(Color.BLACK);
        // Memberi ruang tepi horizontal agar tanda seru tambahan saat hover tidak terpotong
        labelSuara.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));

        // Membuat popup menu klik kanan sebagai improvisasi interaksi cepat pada tiap kartu hewan
        JPopupMenu popupMenu = new JPopupMenu();
        // Membuat opsi popup untuk menyapa hewan yang sedang diklik kanan
        JMenuItem opsiSapa = new JMenuItem("Sapa " + namaHewan);
        // Menghubungkan opsi popup sapa ke method tampilkanSapaanHewan agar pesannya konsisten dengan klik kiri
        opsiSapa.addActionListener(e -> tampilkanSapaanHewan(namaHewan, sapaanKhusus));
        // Membuat opsi popup tambahan untuk menampilkan fakta singkat tentang hewan tersebut
        JMenuItem opsiInfo = new JMenuItem("Fakta Singkat " + namaHewan);
        // Menampilkan dialog informasi fakta singkat hewan ketika opsi ini dipilih pengguna
        opsiInfo.addActionListener(e -> JOptionPane.showMessageDialog(this, faktaHewan, "Info " + namaHewan, JOptionPane.INFORMATION_MESSAGE));
        // Menambahkan opsi sapa ke dalam popup menu
        popupMenu.add(opsiSapa);
        // Menambahkan opsi fakta singkat di bawah opsi sapa pada popup menu
        popupMenu.add(opsiInfo);

        // Memasang MouseAdapter pada gambar hewan untuk menangani hover, klik kiri sapaan, dan klik kanan popup
        labelGambar.addMouseListener(new MouseAdapter() {
            // Meng-override mouseEntered untuk mengaktifkan sorotan biru saat kursor memasuki area gambar
            @Override
            public void mouseEntered(MouseEvent e) {
                // Memasang border biru pada gambar sebagai penanda visual bahwa hewan sedang disorot
                labelGambar.setBorder(borderHover);
                // Mengubah warna teks suara menjadi biru selaras dengan border sorotan gambar
                labelSuara.setForeground(Color.BLUE);
                // Menambahkan tanda seru di akhir teks suara sebagai respons interaktif saat hover
                labelSuara.setText(teksSuara + "!");
                // Memberi warna latar biru muda pada kartu sebagai efek hover tambahan
                panelKartu.setBackground(warnaHoverKartu);
            }

            // Meng-override mouseExited untuk memulihkan tampilan gambar dan teks suara saat kursor keluar
            @Override
            public void mouseExited(MouseEvent e) {
                // Mengembalikan border gambar ke border transparan semula tanpa menggeser tata letak
                labelGambar.setBorder(borderNormal);
                // Mengembalikan warna teks suara menjadi hitam seperti kondisi awal
                labelSuara.setForeground(Color.BLACK);
                // Menghapus tambahan tanda seru sehingga isi teks suara kembali persis seperti semula
                labelSuara.setText(teksSuara);
                // Mengembalikan warna latar belakang kartu menjadi putih bersih
                panelKartu.setBackground(Color.WHITE);
            }

            // Meng-override mouseClicked untuk menampilkan dialog sapaan khusus ketika gambar diklik kiri
            @Override
            public void mouseClicked(MouseEvent e) {
                // Memastikan hanya klik kiri yang memicu dialog sapaan agar tidak bentrok dengan popup klik kanan
                if (SwingUtilities.isLeftMouseButton(e)) {
                    // Menampilkan dialog sapaan unik milik hewan yang diklik
                    tampilkanSapaanHewan(namaHewan, sapaanKhusus);
                }
            }

            // Meng-override mousePressed untuk menangani pemicu popup klik kanan pada OS non-Windows
            @Override
            public void mousePressed(MouseEvent e) {
                // Memeriksa apakah event mouse ini merupakan pemicu popup menu sistem operasi
                if (e.isPopupTrigger()) {
                    // Memunculkan popup menu tepat di titik koordinat kursor di atas gambar
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }

            // Meng-override mouseReleased untuk menangani pemicu popup klik kanan standar pada Windows
            @Override
            public void mouseReleased(MouseEvent e) {
                // Memeriksa apakah pelepasan tombol mouse ini memicu popup menu di Windows
                if (e.isPopupTrigger()) {
                    // Memunculkan popup menu tepat di titik koordinat kursor di atas gambar
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        // Meletakkan wadah gambar di area tengah panel kartu
        panelKartu.add(panelWadahGambar, BorderLayout.CENTER);
        // Meletakkan label suara hewan di bagian bawah panel kartu
        panelKartu.add(labelSuara, BorderLayout.SOUTH);

        // Mengembalikan panel kartu yang sudah siap dipasang ke dalam panel galeri
        return panelKartu;
    }

    // Method pembantu ini memusatkan format dialog sapaan individu agar konsisten antara klik kiri dan popup menu
    private void tampilkanSapaanHewan(String namaHewan, String sapaanKhusus) {
        // Membentuk kalimat dialog sesuai format "<nama hewan> berkata: \"<sapaan>\"" pada ketentuan soal
        String pesan = namaHewan + " berkata: \"" + sapaanKhusus + "\"";
        // Menampilkan dialog informasi berjudul "Sapa <nama hewan>" di tengah jendela induk
        JOptionPane.showMessageDialog(this, pesan, "Sapa " + namaHewan, JOptionPane.INFORMATION_MESSAGE);
    }

    // Method ini membuat tombol "Sapa Mereka!" di bagian bawah jendela lengkap dengan dialog empat baris sapaan
    private JButton buatTombolSapa() {
        // Membuat tombol dengan label "Sapa Mereka!" sesuai tampilan pada soal
        JButton tombolSapa = new JButton("Sapa Mereka!");
        // Mengatur huruf tombol menjadi tebal agar menonjol sebagai aksi utama bagian bawah
        tombolSapa.setFont(new Font("SansSerif", Font.BOLD, 14));
        // Mengubah kursor tombol menjadi bentuk tangan agar terasa responsif saat diarahkan kursor
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Mengatur tinggi preferensi tombol 36 piksel sementara lebarnya otomatis mengikuti lebar jendela
        tombolSapa.setPreferredSize(new Dimension(0, 36));
        // Menambahkan tooltip singkat untuk menjelaskan fungsi tombol saat kursor berhenti di atasnya
        tombolSapa.setToolTipText("Klik untuk mengirim sapaan ke ketiga hewan sekaligus");

        // Menambahkan MouseAdapter pada tombol sebagai efek hover tambahan agar teks berubah biru saat disorot
        tombolSapa.addMouseListener(new MouseAdapter() {
            // Meng-override mouseEntered untuk memberi sorotan warna biru pada teks tombol saat kursor masuk
            @Override
            public void mouseEntered(MouseEvent e) {
                // Mengubah warna teks tombol ke biru agar serasi dengan efek sorotan kartu hewan
                tombolSapa.setForeground(new Color(0, 120, 215));
            }

            // Meng-override mouseExited untuk mengembalikan warna teks tombol saat kursor keluar
            @Override
            public void mouseExited(MouseEvent e) {
                // Memulihkan warna teks tombol kembali menjadi hitam seperti keadaan awal
                tombolSapa.setForeground(Color.BLACK);
            }
        });

        // Menambahkan ActionListener agar penekanan tombol memunculkan dialog "Sapaan Terkirim"
        tombolSapa.addActionListener(e -> {
            // Menyusun empat baris sapaan yang sama persis dengan contoh tampilan pada soal
            String pesanSapaan = "Halo teman-teman kecil!\nAnjing: Guk Guk!\nKucing: Meow Meow!\nHamster: Ciittt Cittt!";
            // Menampilkan dialog informasi berjudul "Sapaan Terkirim" kepada pengguna
            JOptionPane.showMessageDialog(this, pesanSapaan, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
        });

        // Mengembalikan tombol sapa yang siap dipasang di area SOUTH frame utama
        return tombolSapa;
    }

    // Method tunggal konfirmasi keluar yang dipanggil bersama oleh tombol X jendela dan menu item "Keluar"
    private void konfirmasiKeluar() {
        // Menampilkan dialog konfirmasi Ya/Tidak dengan judul dan pesan persis seperti ketentuan soal
        int pilihan = JOptionPane.showConfirmDialog(this, "Kamu yakin gamau sapa mereka :(", "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        // Menghentikan aplikasi hanya jika pengguna memilih Ya; selain itu jendela tetap dibiarkan terbuka
        if (pilihan == JOptionPane.YES_OPTION) {
            // Menutup seluruh proses JVM secara normal setelah pengguna mengonfirmasi keluar
            System.exit(0);
        }
    }

    // Method main sebagai titik masuk program untuk menerapkan Look and Feel OS lalu membuka frame di EDT
    public static void main(String[] args) {
        // Membungkus pengaturan tampilan sistem dalam try-catch agar program tetap jalan bila Look and Feel gagal dimuat
        try {
            // Mengaktifkan Look and Feel bawaan sistem operasi supaya gaya tombol dan dialog sesuai gambar soal
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Mengubah teks tombol Yes bawaan JOptionPane menjadi "Ya" sesuai ketentuan dialog Ya/Tidak
            UIManager.put("OptionPane.yesButtonText", "Ya");
            // Mengubah teks tombol No bawaan JOptionPane menjadi "Tidak" sesuai ketentuan dialog Ya/Tidak
            UIManager.put("OptionPane.noButtonText", "Tidak");
        } catch (Exception e) {
            // Membiarkan program melanjutkan dengan tampilan bawaan Swing jika pengaturan tema sistem gagal
        }

        // Menjalankan pembuatan dan tampilan jendela di Event Dispatch Thread demi keamanan thread komponen Swing
        SwingUtilities.invokeLater(() -> {
            // Membuat objek jendela aplikasi Galeri Hewan dari kelas Soal1YVG
            Soal1YVG aplikasi = new Soal1YVG();
            // Menampilkan jendela aplikasi ke layar pengguna
            aplikasi.setVisible(true);
        });
    }
}
