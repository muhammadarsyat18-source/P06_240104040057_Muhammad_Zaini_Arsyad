package id.antasari.p06.wargahub.ui
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
@Composable
fun WelcomeScreen(start: () -> Unit) {
    var privacy by remember { mutableStateOf(false) }
    Page {
        Row(modifier=Modifier.testTag("welcome")) { Brand() }
        Neighborhood()
        Text("Suara warga, dari lingkungan kita.",style=MaterialTheme.typography.headlineLarge)
        Text("Catat masalah di sekitar Anda dan pantau statusnya dari satu tempat.",
            style=MaterialTheme.typography.bodyLarge)
        InfoCard("Simulasi lokal", "Gunakan data fiktif. Laporan disimpan di perangkat ini dan tidak dikirim ke kelurahan.")
        Action("Mulai", "mulai", click=start)
        TextButton(onClick={ privacy=true }) { Text("Baca privasi aplikasi") }
    }
    if (privacy) PrivacyDialog { privacy=false }
}
@Composable
fun LoginScreen(busy: Boolean, error: String?, submit: (String, String) -> Unit,
    back: () -> Unit) {
    BackHandler(enabled=busy) { }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }
    Page {
        Brand()
        Text("Masuk ke akun demo", style=MaterialTheme.typography.headlineLarge)
        Text("Pilih akun warga atau petugas untuk melanjutkan.")
        OutlinedTextField(email, { email=it }, label={ Text("Email demo") },
            singleLine=true, enabled=!busy,
            keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Email),
            modifier=Modifier.fillMaxWidth().testTag("email"))
        OutlinedTextField(password, { password=it }, label={ Text("Kata sandi") },
            singleLine=true, enabled=!busy,
            keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Password),
            visualTransformation=if (visible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon={ IconButton(onClick={ visible=!visible }) {
                Icon(if (visible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription=if (visible) "Sembunyikan kata sandi" else "Tampilkan kata sandi")
            } }, modifier=Modifier.fillMaxWidth().testTag("password"))
        if (busy) LinearProgressIndicator(Modifier.fillMaxWidth())
        if (error != null) ErrorText(error, "login_error")
        Action(if (busy) "Memeriksa akun…" else "Masuk", "masuk", !busy) { submit(email, password) }
        TextButton(onClick=back, enabled=!busy) { Text("Kembali") }
        InfoCard("Akun latihan", "nadia@zaini.local, raka@zaini.local, atau petugas@zaini.local. " +
            "Lihat kata sandi di bagian Akun demo pada README proyek Zaini.")
    }
}
