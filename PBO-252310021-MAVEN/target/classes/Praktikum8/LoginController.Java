package Praktikum8;

import java.util.HashMap;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    // Penyimpanan data dummy (Username -> Password)
    private final Map<String, String> akunDummy = new HashMap<>();

    public LoginController() {
        // Daftar akun dummy yang bisa dipakai login
        akunDummy.put("admin", "12345");
        akunDummy.put("mahasiswa", "pbo2026");
        akunDummy.put("budi", "rahasia");
    }

    @FXML
    private void handleLogin() {
        String user = txtUsername.getText().trim();
        String pass = txtPassword.getText().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            tampilkanPopup(Alert.AlertType.WARNING, "Peringatan", "Username dan Password wajib diisi!");
            return;
        }

        // Cek apakah username ada dan password-nya cocok
        if (akunDummy.containsKey(user) && akunDummy.get(user).equals(pass)) {
            tampilkanPopup(Alert.AlertType.INFORMATION, "Login Berhasil", "Selamat datang, " + user + "!");
        } else {
            tampilkanPopup(Alert.AlertType.ERROR, "Login Gagal", "Username atau Password tidak sesuai.");
        }
    }

    private void tampilkanPopup(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
