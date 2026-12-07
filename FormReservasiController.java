package com.mycompany.sistemreservasiruangbelajarkampus;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class FormReservasiController {
    @FXML private TextField txtKode;
    @FXML private TextField txtNama;
    @FXML private TextField txtNim;
    @FXML private TextField txtHP;
    @FXML private TextField txtDurasi;
    @FXML private TextField txtDetail1;
    @FXML private TextField txtDetail2;
    @FXML private DatePicker dpTanggal;
    @FXML private ComboBox<String> cbJenis;
    @FXML private CheckBox chkFasilitas;
    @FXML private CheckBox chkSetuju;
    @FXML private TextArea txtCatatan;
    @FXML private Label lblDetail1;
    @FXML private Label lblDetail2;
    @FXML private Label lblStatus;
    private PengelolaReservasi pengelola;
    private Runnable setelahSimpan;
    public void setData(
            PengelolaReservasi pengelola,
            Runnable setelahSimpan) {

        this.pengelola = pengelola;
        this.setelahSimpan = setelahSimpan;
    }

    @FXML
    public void initialize() {

        cbJenis.getItems().addAll(
                "Ruang Kelas",
                "Laboratorium",
                "Ruang Seminar"
        );

        cbJenis.setValue("Ruang Kelas");

        cbJenis.setOnAction(
                event -> ubahDetailForm()
        );

        txtNama.setOnKeyReleased(
                this::handleNamaKeyReleased
        );

        ubahDetailForm();
    }

    private void ubahDetailForm() {

        String jenis = cbJenis.getValue();

        if (jenis == null) {
            return;
        }

        if (jenis.equals("Ruang Kelas")) {

            lblDetail1.setText("Kapasitas:");
            lblDetail2.setVisible(false);
            lblDetail2.setManaged(false);

            txtDetail2.setVisible(false);
            txtDetail2.setManaged(false);

            txtDetail1.setPromptText("5-100 orang");

            chkFasilitas.setText("Memiliki proyektor");
            chkFasilitas.setVisible(true);
            chkFasilitas.setManaged(true);

        } else if (jenis.equals("Laboratorium")) {

            lblDetail1.setText("Jenis Laboratorium:");
            lblDetail2.setText("Jumlah Komputer:");

            lblDetail2.setVisible(true);
            lblDetail2.setManaged(true);

            txtDetail2.setVisible(true);
            txtDetail2.setManaged(true);

            txtDetail1.setPromptText("Contoh: Lab Pemrograman");
            txtDetail2.setPromptText("1-100 komputer");

            chkFasilitas.setVisible(false);
            chkFasilitas.setManaged(false);

        } else {

            lblDetail1.setText("Kapasitas Seminar:");
            lblDetail2.setVisible(false);
            lblDetail2.setManaged(false);

            txtDetail2.setVisible(false);
            txtDetail2.setManaged(false);

            txtDetail1.setPromptText("10-300 orang");

            chkFasilitas.setText("Memiliki sound system");
            chkFasilitas.setVisible(true);
            chkFasilitas.setManaged(true);
        }

        txtDetail1.clear();
        txtDetail2.clear();
        chkFasilitas.setSelected(false);
    }

    @FXML
    private void handleSimpan(ActionEvent event) {

        try {

            String kode = txtKode.getText().trim();
            String nama = txtNama.getText().trim();
            String nim = txtNim.getText().trim();
            String hp = txtHP.getText().trim();
            String jenis = cbJenis.getValue();

            if (kode.isEmpty()
                    || nama.isEmpty()
                    || nim.isEmpty()
                    || hp.isEmpty()
                    || dpTanggal.getValue() == null
                    || txtDurasi.getText().trim().isEmpty()
                    || txtDetail1.getText().trim().isEmpty()) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Peringatan",
                        "Semua kolom wajib harus diisi."
                );

                return;
            }

            if (pengelola == null) {
                throw new IllegalStateException(
                        "Data pengelola belum terhubung."
                );
            }

            if (!nim.matches("\\d{8,15}")) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "NIM Tidak Valid",
                        "NIM harus terdiri dari 8-15 digit."
                );

                return;
            }

            if (!hp.matches("\\d{10,15}")) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Nomor HP Tidak Valid",
                        "Nomor HP harus terdiri dari 10-15 digit."
                );

                return;
            }

            int durasi = Integer.parseInt(
                    txtDurasi.getText().trim()
            );

            if (durasi < 1 || durasi > 12) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Durasi Tidak Valid",
                        "Durasi harus antara 1-12 jam."
                );

                return;
            }

            for (Reservasi r : pengelola.getDaftarReservasi()) {

                if (r.getKodeReservasi()
                        .equalsIgnoreCase(kode)) {

                    tampilkanAlert(
                            Alert.AlertType.WARNING,
                            "Kode Duplikat",
                            "Kode reservasi sudah digunakan."
                    );

                    return;
                }
            }

            if (!chkSetuju.isSelected()) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Persetujuan",
                        "Silakan setujui data reservasi."
                );

                return;
            }

            Pengguna pengguna = new Pengguna(
                    nama,
                    nim,
                    hp
            );

            String tanggal = dpTanggal.getValue().format(
                    DateTimeFormatter.ofPattern("dd-MM-yyyy")
            );

            Reservasi reservasiBaru;

            if (jenis.equals("Ruang Kelas")) {

                int kapasitas = Integer.parseInt(
                        txtDetail1.getText().trim()
                );

                if (kapasitas < 5 || kapasitas > 100) {
                    throw new IllegalArgumentException(
                            "Kapasitas kelas harus 5-100 orang."
                    );
                }

                reservasiBaru = new RuangKelas(
                        kode,
                        pengguna,
                        tanggal,
                        durasi,
                        kapasitas,
                        chkFasilitas.isSelected()
                );

            } else if (jenis.equals("Laboratorium")) {

                String jenisLab = txtDetail1.getText().trim();

                if (txtDetail2.getText().trim().isEmpty()) {
                    tampilkanAlert(
                            Alert.AlertType.WARNING,
                            "Peringatan",
                            "Jumlah komputer wajib diisi."
                    );
                    return;
                }

                int komputer = Integer.parseInt(
                        txtDetail2.getText().trim()
                );

                if (komputer < 1 || komputer > 100) {
                    throw new IllegalArgumentException(
                            "Jumlah komputer harus 1-100."
                    );
                }

                reservasiBaru = new RuangLaboratorium(
                        kode,
                        pengguna,
                        tanggal,
                        durasi,
                        komputer,
                        jenisLab
                );

            } else if (jenis.equals("Ruang Seminar")) {

                int kapasitas = Integer.parseInt(
                        txtDetail1.getText().trim()
                );

                if (kapasitas < 10 || kapasitas > 300) {
                    throw new IllegalArgumentException(
                            "Kapasitas seminar harus 10-300 orang."
                    );
                }

                reservasiBaru = new RuangSeminar(
                        kode,
                        pengguna,
                        tanggal,
                        durasi,
                        kapasitas,
                        chkFasilitas.isSelected()
                );

            } else {
                throw new IllegalArgumentException(
                        "Jenis ruangan belum dipilih."
                );
            }

            Alert konfirmasi = new Alert(
                    Alert.AlertType.CONFIRMATION
            );

            konfirmasi.setTitle("Konfirmasi Reservasi");
            konfirmasi.setHeaderText("Simpan Data Reservasi?");
            konfirmasi.setContentText(
                    "Apakah Anda yakin ingin menyimpan reservasi "
                    + kode + "?"
            );

            Optional<ButtonType> hasil =
                    konfirmasi.showAndWait();

            if (hasil.isPresent()
                    && hasil.get() == ButtonType.OK) {

                pengelola.tambahPengguna(pengguna);
                pengelola.tambahReservasi(reservasiBaru);

                PenyimpananReservasi.catatLog(
                        "Reservasi baru: " + kode
                        + " | Pemesan: " + nama
                        + " | Tanggal: " + tanggal
                );

                if (!txtCatatan.getText().trim().isEmpty()) {

                    PenyimpananReservasi.catatLog(
                            "Catatan " + kode + ": "
                            + txtCatatan.getText().trim()
                    );
                }

                PenyimpananReservasi.simpanData(pengelola);

                if (setelahSimpan != null) {
                    setelahSimpan.run();
                }

                lblStatus.setText(
                        "Reservasi berhasil disimpan!"
                );

                tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Berhasil",
                        "Data reservasi berhasil ditambahkan."
                );

                kosongkanForm();
            }

        } catch (NumberFormatException e) {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Input",
                    "Kapasitas, durasi, dan jumlah komputer "
                    + "harus berupa angka."
            );

        } catch (IllegalArgumentException e) {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Data Tidak Valid",
                    e.getMessage()
            );

        } catch (Exception e) {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan Sistem",
                    "Terjadi kesalahan: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    @FXML
    private void handleCatatan(ActionEvent event) {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Catatan Reservasi");
        dialog.setHeaderText("Tambah Catatan");
        dialog.setContentText("Masukkan catatan:");

        Optional<String> hasil = dialog.showAndWait();

        hasil.ifPresent(catatan -> {

            if (!catatan.trim().isEmpty()) {

                txtCatatan.appendText(catatan + "\n");

                lblStatus.setText(
                        "Catatan berhasil ditambahkan."
                );
            }
        });
    }

    @FXML
    private void handleNamaKeyReleased(KeyEvent event) {

        lblStatus.setText(
                "Sedang mengisi nama: "
                + txtNama.getText()
        );
    }

    @FXML
    private void handleMouseEntered(MouseEvent event) {

        Node tombol = (Node) event.getSource();

        tombol.setStyle(
                "-fx-background-color: #174779;"
                + "-fx-text-fill: white;"
        );
    }

    @FXML
    private void handleMouseExited(MouseEvent event) {

        Node tombol = (Node) event.getSource();

        tombol.setStyle(
                "-fx-background-color: #2864a5;"
                + "-fx-text-fill: white;"
        );
    }

    @FXML
    private void handleBersihkan(ActionEvent event) {

        kosongkanForm();

        lblStatus.setText(
                "Form berhasil dikosongkan."
        );
    }

    private void kosongkanForm() {

        txtKode.clear();
        txtNama.clear();
        txtNim.clear();
        txtHP.clear();
        txtDurasi.clear();
        txtDetail1.clear();
        txtDetail2.clear();

        dpTanggal.setValue(null);

        cbJenis.setValue("Ruang Kelas");

        chkFasilitas.setSelected(false);
        chkSetuju.setSelected(false);

        txtCatatan.clear();

        ubahDetailForm();
    }

    private void tampilkanAlert(
            Alert.AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

}
