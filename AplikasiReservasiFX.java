package com.mycompany.sistemreservasiruangbelajarkampus;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;

import javafx.fxml.FXMLLoader;
import javafx.stage.Modality;
import java.io.IOException;

public class AplikasiReservasiFX extends Application {

    private Stage primaryStage;

    private PengelolaReservasi pengelola;

    private ArrayList<Reservasi> daftarReservasi;

    private Label lblStatus;
    private Label lblTotal;

    private ListView<Reservasi> listReservasi;

    private TextField txtCari;

    private TextField txtKode;
    private TextField txtNama;
    private TextField txtNim;
    private TextField txtHP;
    private TextField txtTanggal;
    private TextField txtDurasi;

    private ComboBox<String> cbJenis;

    private Label lblDetail1;
    private Label lblDetail2;

    private TextField txtDetail1;
    private TextField txtDetail2;

    private TextArea txtInformasi;

    @Override
    public void start(Stage stage) {

        primaryStage = stage;

        // Memuat data dari file sebelumnya
        pengelola = PenyimpananReservasi.muatData();

        daftarReservasi = pengelola.getDaftarReservasi();

        // Membuat data contoh jika belum ada
        if (daftarReservasi.isEmpty()) {

            buatDataAwal();

        }

        // Mengatur Stage
        primaryStage.setTitle(
                "Sistem Reservasi Ruang Belajar Kampus"
        );

        primaryStage.setMinWidth(850);
        primaryStage.setMinHeight(600);

        primaryStage.centerOnScreen();

        // Menyimpan data saat aplikasi ditutup
        primaryStage.setOnCloseRequest(event -> {

            PenyimpananReservasi.simpanData(pengelola);

        });

        // Menampilkan halaman login
        tampilkanLogin();

        primaryStage.show();
    }

    private void buatDataAwal() {

        Pengguna p1 = new Pengguna(
                "Alya Putri",
                "251101001",
                "081234567890"
        );

        Pengguna p2 = new Pengguna(
                "Bima Saputra",
                "251101002",
                "082345678901"
        );

        Pengguna p3 = new Pengguna(
                "Citra Lestari",
                "251101003",
                "083456789012"
        );

        Pengguna p4 = new Pengguna(
                "Dina Maharani",
                "251101004",
                "084567890123"
        );

        pengelola.tambahPengguna(p1);
        pengelola.tambahPengguna(p2);
        pengelola.tambahPengguna(p3);
        pengelola.tambahPengguna(p4);

        pengelola.tambahReservasi(
                new RuangKelas(
                        "R-001", p1, "05-12-2026",
                        2, 30, true
                )
        );

        pengelola.tambahReservasi(
                new RuangLaboratorium(
                        "R-002", p2, "06-12-2026",
                        3, 25, "Lab Pemrograman"
                )
        );

        pengelola.tambahReservasi(
                new RuangKelas(
                        "R-003", p3, "07-12-2026",
                        1, 20, false
                )
        );

        pengelola.tambahReservasi(
                new RuangSeminar(
                        "R-004", p4, "08-12-2026",
                        2, 100, true
                )
        );
    }

    private void tampilkanLogin() {

        VBox root = new VBox(15);

        root.setPadding(new Insets(35));

        root.setAlignment(Pos.CENTER);

        root.setStyle(
                "-fx-background-color: #eef4ff;"
        );

        Label judul = new Label(
                "SISTEM RESERVASI RUANG BELAJAR"
        );

        judul.setStyle(
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #244b80;"
        );

        Label subjudul = new Label(
                "UNIVERSITAS LAMPUNG"
        );

        Label lblUsername = new Label("Username");

        TextField txtUsername = new TextField();

        txtUsername.setPromptText(
                "Masukkan username"
        );

        txtUsername.setMaxWidth(280);

        Label lblPassword = new Label("Password");

        PasswordField txtPassword =
                new PasswordField();

        txtPassword.setPromptText(
                "Masukkan password"
        );

        txtPassword.setMaxWidth(280);

        Label lblPesan = new Label(
                "Silakan login untuk masuk ke aplikasi."
        );

        Button btnMasuk = new Button("MASUK");

        btnMasuk.setPrefWidth(280);

        btnMasuk.setStyle(
                "-fx-background-color: #2864a5;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        Button btnReset = new Button("RESET");

        btnReset.setPrefWidth(280);

        // ActionEvent Login
        Runnable prosesLogin = () -> {

            String username =
                    txtUsername.getText().trim();

            String password =
                    txtPassword.getText();

            if (username.equals("admin")
                    && password.equals("1234")) {

                lblPesan.setText(
                        "Login berhasil!"
                );

                PenyimpananReservasi.catatLog(
                        "Admin berhasil login."
                );

                tampilkanDashboard();

            } else {

                lblPesan.setText(
                        "Username atau password salah!"
                );

            }
        };

        btnMasuk.setOnAction(
                event -> prosesLogin.run()
        );

        // Enter untuk login
        txtPassword.setOnKeyPressed(event -> {

            if (event.getCode() == KeyCode.ENTER) {

                prosesLogin.run();

            }

        });

        // Tombol reset
        btnReset.setOnAction(event -> {

            txtUsername.clear();

            txtPassword.clear();

            lblPesan.setText(
                    "Form login berhasil direset."
            );

        });

        // MouseEvent Hover
        btnMasuk.setOnMouseEntered(event -> {

            btnMasuk.setStyle(
                    "-fx-background-color: #174779;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;"
            );

        });

        btnMasuk.setOnMouseExited(event -> {

            btnMasuk.setStyle(
                    "-fx-background-color: #2864a5;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;"
            );

        });

        root.getChildren().addAll(
                judul,
                subjudul,
                lblUsername,
                txtUsername,
                lblPassword,
                txtPassword,
                btnMasuk,
                btnReset,
                lblPesan
        );

        Scene sceneLogin = new Scene(
                root, 650, 500
        );

        primaryStage.setTitle(
                "Login - Sistem Reservasi Kampus"
        );

        primaryStage.setResizable(false);

        primaryStage.setScene(sceneLogin);

        primaryStage.centerOnScreen();
    }

    private void tampilkanDashboard() {

        BorderPane root = new BorderPane();

        root.setPadding(new Insets(15));

        root.setStyle(
                "-fx-background-color: #f3f6fb;"
        );

        // BAGIAN ATAS
        HBox header = new HBox(15);

        header.setAlignment(Pos.CENTER_LEFT);

        header.setPadding(new Insets(15));

        header.setStyle(
                "-fx-background-color: #244b80;"
        );

        Label judul = new Label(
                "DASHBOARD RESERVASI KAMPUS"
        );

        judul.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Region ruang = new Region();

        HBox.setHgrow(
                ruang, Priority.ALWAYS
        );

        Button btnLogout = new Button("LOGOUT");

        btnLogout.setOnAction(event -> {

            PenyimpananReservasi.simpanData(
                    pengelola
            );

            tampilkanLogin();

        });

        header.getChildren().addAll(
                judul, ruang, btnLogout
        );

        root.setTop(header);

        // BAGIAN KIRI : SIDEBAR
        VBox sidebar = new VBox(15);

        sidebar.setPadding(new Insets(20));

        sidebar.setPrefWidth(180);

        sidebar.setStyle(
                "-fx-background-color: #e1ebf8;"
        );

        Label lblMenu = new Label("MENU UTAMA");

        Button btnReservasi = new Button(
                "Form Reservasi"
        );

        Button btnPengguna = new Button(
                "Data Pengguna"
        );

        Button btnFasilitas = new Button(
                "Fasilitas Kampus"
        );

        Button btnSimpan = new Button(
                "Simpan Data"
        );

        Button btnRiwayat = new Button(
                "Riwayat Log"
        );

        sidebar.getChildren().addAll(
                lblMenu,
                btnReservasi,
                btnPengguna,
                btnFasilitas,
                btnSimpan,
                btnRiwayat
        );

        root.setLeft(sidebar);

        // BAGIAN TENGAH
        VBox center = new VBox(12);

        center.setPadding(new Insets(15));

        Label lblSelamat = new Label(
                "Selamat Datang di Sistem Reservasi"
        );

        lblSelamat.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;"
        );

        lblTotal = new Label();

        lblTotal.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-text-fill: #2864a5;"
        );

        // FORM RESERVASI
        GridPane form = buatFormReservasi();

        // PENCARIAN
        HBox pencarian = new HBox(10);

        pencarian.setAlignment(
                Pos.CENTER_LEFT
        );

        txtCari = new TextField();

        txtCari.setPromptText(
                "Cari kode atau nama pemesan..."
        );

        txtCari.setPrefWidth(300);

        Button btnCari = new Button("Cari");

        pencarian.getChildren().addAll(
                txtCari,
                btnCari
        );

        // DAFTAR RESERVASI
        listReservasi = new ListView<>();

        listReservasi.setPrefHeight(180);

        listReservasi.setCellFactory(param ->
                new ListCell<Reservasi>() {

            @Override
            protected void updateItem(
                    Reservasi item,
                    boolean empty) {

                super.updateItem(item, empty);

                if (empty || item == null) {

                    setText(null);

                } else {

                    setText(
                            item.getKodeReservasi()
                            + " | "
                            + item.getPengguna().getNama()
                            + " | "
                            + item.getTanggal()
                    );

                }
            }
        });

        // INFORMASI DETAIL
        txtInformasi = new TextArea();

        txtInformasi.setEditable(false);

        txtInformasi.setPromptText(
                "Pilih reservasi untuk melihat detail."
        );

        txtInformasi.setPrefHeight(120);

        lblStatus = new Label(
                "Sistem siap digunakan."
        );

        center.getChildren().addAll(
                lblSelamat,
                lblTotal,
                form,
                pencarian,
                listReservasi,
                txtInformasi,
                lblStatus
        );

        root.setCenter(center);

        // BAGIAN BAWAH
        HBox footer = new HBox();

        footer.setPadding(new Insets(10));

        Label lblFooter = new Label(
                "Sistem Reservasi Ruang Belajar Kampus | JavaFX"
        );

        footer.getChildren().add(lblFooter);

        root.setBottom(footer);

        // EVENT TOMBOL PENCARIAN
        btnCari.setOnAction(event ->
                cariData()
        );

        // KeyEvent: pencarian langsung
        txtCari.setOnKeyReleased(event ->
                cariData()
        );

        // Event saat memilih data
        listReservasi.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, lama, baru) -> {

                    if (baru != null) {

                        tampilkanDetail(baru);

                    }

                });

        // MouseEvent: double click
        listReservasi.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                Reservasi dipilih =
                        listReservasi.getSelectionModel()
                                .getSelectedItem();

                if (dipilih != null) {

                    tampilkanDetail(dipilih);

                    tampilkanPesan(
                            "Detail Reservasi",
                            "Kode Reservasi: "
                            + dipilih.getKodeReservasi()
                    );

                }

            }

        });

        // Tombol tambah reservasi
        btnReservasi.setOnAction(event -> {

            bukaFormReservasiFXML();

        });

        // Tombol pengguna
        btnPengguna.setOnAction(event -> {

            StringBuilder data =
                    new StringBuilder();

            data.append(
                    "===== DATA PENGGUNA =====\n\n"
            );

            for (Pengguna p :
                    pengelola.getDataPengguna().values()) {

                data.append(
                        "Nama: " + p.getNama()
                        + "\nNIM: " + p.getNim()
                        + "\nHP: " + p.getNomorHP()
                        + "\n\n"
                );

            }

            txtInformasi.setText(
                    data.toString()
            );

        });

        // Tombol fasilitas
        btnFasilitas.setOnAction(event -> {

            txtInformasi.setText(
                    "===== FASILITAS KAMPUS =====\n\n"
                    + "Nama: Ruang Belajar Kampus\n"
                    + "Lokasi: Gedung Perkuliahan Unila\n"
                    + "Status: Tersedia"
            );

        });

        // Tombol simpan
        btnSimpan.setOnAction(event -> {

            PenyimpananReservasi.simpanData(
                    pengelola
            );

            lblStatus.setText(
                    "Data berhasil disimpan."
            );

        });

        // Tombol riwayat
            btnRiwayat.setOnAction(event -> {

                String riwayat =
                        PenyimpananReservasi.bacaLogKeString();

                txtInformasi.setText(
                        "===== RIWAYAT AKTIVITAS =====\n\n"
                        + riwayat
                );

                lblStatus.setText(
                        "Riwayat aktivitas berhasil ditampilkan."
                );

            });

        perbaruiDaftar();

        Scene sceneDashboard = new Scene(
        root, 1100, 750
);
        
        sceneDashboard.setOnKeyPressed(event -> {

            if (event.isControlDown()
                    && event.getCode() == KeyCode.S) {

                PenyimpananReservasi.simpanData(pengelola);

                lblStatus.setText(
                        "Data berhasil disimpan menggunakan Ctrl + S."
                );
            }

            if (event.getCode() == KeyCode.ESCAPE) {

                txtCari.clear();

                perbaruiDaftar();

                txtInformasi.clear();

                lblStatus.setText(
                        "Pencarian berhasil dibersihkan."
                );
            }

        });

        primaryStage.setTitle(
                "Dashboard - Sistem Reservasi Kampus"
        );

        primaryStage.setResizable(true);

        primaryStage.setMinWidth(850);

        primaryStage.setMinHeight(600);

        primaryStage.setScene(
                sceneDashboard
        );

        primaryStage.centerOnScreen();
    }
    
        private void bukaFormReservasiFXML() {

        try {

            FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                    "/com/mycompany/sistemreservasiruangbelajarkampus/FormReservasi.fxml"
                )
            );

            Scene scene = new Scene(loader.load());

                FormReservasiController controller =
                    loader.getController();

            controller.setData(
                    pengelola,
                    this::perbaruiDaftar
            );

            Stage formStage = new Stage();

            formStage.setTitle("Form Reservasi Ruangan");

            formStage.initOwner(primaryStage);

            formStage.initModality(Modality.WINDOW_MODAL);

            formStage.setScene(scene);

            formStage.setResizable(false);

            formStage.showAndWait();

            } catch (IOException | RuntimeException e) {

            tampilkanPesan(
                    "Kesalahan Sistem",
                    "Form reservasi gagal dibuka: " + e.getMessage()
            );

            e.printStackTrace();

        }
    }

    private GridPane buatFormReservasi() {

        GridPane grid = new GridPane();

        grid.setHgap(10);

        grid.setVgap(8);

        grid.setPadding(new Insets(12));

        grid.setStyle(
                "-fx-background-color: white;"
        );

        Label judul = new Label(
                "FORM TAMBAH RESERVASI"
        );

        judul.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;"
        );

        grid.add(judul, 0, 0, 2, 1);

        txtKode = new TextField();
        txtKode.setPromptText("Contoh: R-005");
        txtNama = new TextField();
        txtNama.setPromptText("Nama pemesan");
        txtNim = new TextField();
        txtNim.setPromptText("NIM");
        txtHP = new TextField();
        txtHP.setPromptText("Nomor HP");
        txtTanggal = new TextField();
        txtTanggal.setPromptText("dd-mm-yyyy");
        txtDurasi = new TextField();
        txtDurasi.setPromptText("Durasi dalam jam");
        cbJenis = new ComboBox<>();
        cbJenis.getItems().addAll(
                "Ruang Kelas",
                "Laboratorium",
                "Ruang Seminar"
        );

        cbJenis.setValue("Ruang Kelas");

        lblDetail1 = new Label("Kapasitas:");

        lblDetail2 = new Label("Proyektor (y/n):");

        txtDetail1 = new TextField();

        txtDetail2 = new TextField();

        cbJenis.setOnAction(event -> {

            if (cbJenis.getValue().equals(
                    "Ruang Kelas")) {

                lblDetail1.setText("Kapasitas:");

                lblDetail2.setText(
                        "Proyektor (y/n):"
                );

            } else if (cbJenis.getValue().equals(
                    "Laboratorium")) {

                lblDetail1.setText(
                        "Jenis Laboratorium:"
                );

                lblDetail2.setText(
                        "Jumlah Komputer:"
                );

            } else {

                lblDetail1.setText(
                        "Kapasitas Seminar:"
                );

                lblDetail2.setText(
                        "Sound System (y/n):"
                );

            }

        });

        Button btnTambah = new Button(
                "TAMBAH RESERVASI"
        );

        btnTambah.setStyle(
                "-fx-background-color: #2864a5;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        btnTambah.setOnAction(event ->
                tambahReservasi()
        );

        grid.addRow(1, new Label("Kode:"), txtKode);
        grid.addRow(2, new Label("Nama:"), txtNama);
        grid.addRow(3, new Label("NIM:"), txtNim);
        grid.addRow(4, new Label("Nomor HP:"), txtHP);
        grid.addRow(5, new Label("Tanggal:"), txtTanggal);
        grid.addRow(6, new Label("Durasi:"), txtDurasi);
        grid.addRow(7, new Label("Jenis Ruangan:"), cbJenis);
        grid.addRow(8, lblDetail1, txtDetail1);
        grid.addRow(9, lblDetail2, txtDetail2);
        grid.add(btnTambah, 1, 10);

        return grid;
    }

    private void tambahReservasi() {

        try {

            String kode = txtKode.getText().trim();

            String nama = txtNama.getText().trim();

            String nim = txtNim.getText().trim();

            String hp = txtHP.getText().trim();

            String tanggal =
                    txtTanggal.getText().trim();

            int durasi = Integer.parseInt(
                    txtDurasi.getText().trim()
            );

            String jenis = cbJenis.getValue();

            if (kode.isEmpty()
                    || nama.isEmpty()
                    || nim.isEmpty()
                    || hp.isEmpty()
                    || tanggal.isEmpty()) {

                throw new IllegalArgumentException(
                        "Semua data wajib diisi."
                );

            }

            if (!hp.matches("[0-9]{10,15}")) {

                throw new IllegalArgumentException(
                        "Nomor HP harus 10-15 digit."
                );

            }

            if (durasi < 1 || durasi > 12) {

                throw new IllegalArgumentException(
                        "Durasi harus 1 sampai 12 jam."
                );

            }

            for (Reservasi r : daftarReservasi) {

                if (r.getKodeReservasi()
                        .equalsIgnoreCase(kode)) {

                    throw new IllegalArgumentException(
                            "Kode reservasi sudah digunakan."
                    );

                }

            }

            Pengguna pengguna = new Pengguna(
                    nama, nim, hp
            );

            Reservasi reservasiBaru;

            if (jenis.equals("Ruang Kelas")) {

                int kapasitas = Integer.parseInt(
                        txtDetail1.getText().trim()
                );

                if (kapasitas < 5 || kapasitas > 100) {

                    throw new IllegalArgumentException(
                            "Kapasitas kelas harus 5-100."
                    );

                }

                boolean proyektor =
                        txtDetail2.getText()
                                .trim()
                                .equalsIgnoreCase("y");

                reservasiBaru = new RuangKelas(
                        kode, pengguna, tanggal,
                        durasi, kapasitas, proyektor
                );

            } else if (jenis.equals("Laboratorium")) {

                String jenisLab =
                        txtDetail1.getText().trim();

                int komputer = Integer.parseInt(
                        txtDetail2.getText().trim()
                );

                if (jenisLab.isEmpty()
                        || komputer < 1
                        || komputer > 100) {

                    throw new IllegalArgumentException(
                            "Data laboratorium tidak valid."
                    );

                }

                reservasiBaru =
                        new RuangLaboratorium(
                                kode, pengguna, tanggal,
                                durasi, komputer, jenisLab
                        );

            } else {

                int kapasitas = Integer.parseInt(
                        txtDetail1.getText().trim()
                );

                if (kapasitas < 10 || kapasitas > 300) {

                    throw new IllegalArgumentException(
                            "Kapasitas seminar harus 10-300."
                    );

                }

                boolean sound =
                        txtDetail2.getText()
                                .trim()
                                .equalsIgnoreCase("y");

                reservasiBaru = new RuangSeminar(
                        kode, pengguna, tanggal,
                        durasi, kapasitas, sound
                );

            }

            pengelola.tambahPengguna(pengguna);

            pengelola.tambahReservasi(
                    reservasiBaru
            );

            PenyimpananReservasi.catatLog(
                    "Reservasi baru ditambahkan: " + kode
            );

            perbaruiDaftar();

            kosongkanForm();

            lblStatus.setText(
                    "Reservasi berhasil ditambahkan!"
            );

            tampilkanPesan(
                    "Berhasil",
                    "Data reservasi berhasil ditambahkan."
            );

        } catch (NumberFormatException e) {

            tampilkanPesan(
                    "Kesalahan Input",
                    "Durasi, kapasitas, dan jumlah komputer "
                    + "harus berupa angka."
            );

        } catch (IllegalArgumentException e) {

            tampilkanPesan(
                    "Data Tidak Valid",
                    e.getMessage()
            );

        }
    }

    private void cariData() {

        String kataKunci =
                txtCari.getText().trim().toLowerCase();

        ArrayList<Reservasi> hasil =
                new ArrayList<>();

        for (Reservasi r : daftarReservasi) {

            if (r.getKodeReservasi()
                    .toLowerCase()
                    .contains(kataKunci)

                    || r.getPengguna().getNama()
                    .toLowerCase()
                    .contains(kataKunci)) {

                hasil.add(r);

            }

        }

        listReservasi.getItems().setAll(hasil);

        lblStatus.setText(
                "Ditemukan " + hasil.size()
                + " data reservasi."
        );
    }


    private void tampilkanDetail(
            Reservasi reservasi) {

        StringBuilder info =
                new StringBuilder();

        info.append(
                "===== DETAIL RESERVASI =====\n\n"
        );

        info.append(
                "Kode Reservasi: "
                + reservasi.getKodeReservasi()
                + "\n"
        );

        info.append(
                "Nama Pemesan: "
                + reservasi.getPengguna().getNama()
                + "\n"
        );

        info.append(
                "NIM: "
                + reservasi.getPengguna().getNim()
                + "\n"
        );

        info.append(
                "Tanggal: "
                + reservasi.getTanggal()
                + "\n"
        );

        info.append(
                "Durasi: "
                + reservasi.getDurasiJam()
                + " jam\n\n"
        );

        info.append("FASILITAS:\n");

        if (reservasi instanceof RuangKelas) {

            RuangKelas r = (RuangKelas) reservasi;

            info.append(
                    "Jenis: Ruang Kelas\n"
                    + "Kapasitas: "
                    + r.getKapasitas()
                    + " orang\n"
                    + "Proyektor: "
                    + (r.isMemilikiProyektor()
                    ? "Tersedia" : "Tidak tersedia")
            );

        } else if (reservasi instanceof RuangLaboratorium) {

            RuangLaboratorium r =
                    (RuangLaboratorium) reservasi;

            info.append(
                    "Jenis: Laboratorium\n"
                    + "Nama Lab: "
                    + r.getJenisLab()
                    + "\nJumlah Komputer: "
                    + r.getJumlahKomputer()
            );

        } else if (reservasi instanceof RuangSeminar) {

            RuangSeminar r =
                    (RuangSeminar) reservasi;

            info.append(
                    "Jenis: Ruang Seminar\n"
                    + "Kapasitas: "
                    + r.getKapasitas()
                    + " orang\nSound System: "
                    + (r.isMemilikiSoundSystem()
                    ? "Tersedia" : "Tidak tersedia")
            );

        }

        txtInformasi.setText(
                info.toString()
        );
    }


    private void perbaruiDaftar() {

        daftarReservasi =
                pengelola.getDaftarReservasi();

        listReservasi.getItems().setAll(
                daftarReservasi
        );

        lblTotal.setText(
                "Total Reservasi: "
                + daftarReservasi.size()
                + " | Total Pengguna: "
                + pengelola.getDataPengguna().size()
        );
    }


    private void kosongkanForm() {

        txtKode.clear();

        txtNama.clear();

        txtNim.clear();

        txtHP.clear();

        txtTanggal.clear();

        txtDurasi.clear();

        txtDetail1.clear();

        txtDetail2.clear();

        cbJenis.setValue("Ruang Kelas");

        lblDetail1.setText("Kapasitas:");

        lblDetail2.setText("Proyektor (y/n):");

    }

    
    private void tampilkanPesan(
            String judul,
            String pesan) {

        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(judul);

        alert.setHeaderText(null);

        alert.setContentText(pesan);

        alert.showAndWait();
    }

  
    public static void main(String[] args) {

        launch(args);

    }
}