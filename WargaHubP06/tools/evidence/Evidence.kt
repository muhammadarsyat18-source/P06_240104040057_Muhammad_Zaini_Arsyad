package id.antasari.p06.wargahub

import android.graphics.Bitmap
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.semantics.SemanticsActions
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.flow.first
import org.junit.Rule
import org.junit.Test
import java.io.File
class Evidence {
 @get:Rule val rule = createAndroidComposeRule<MainActivity>()
 private val inst get() = InstrumentationRegistry.getInstrumentation()
 private val app get() = rule.activity.application as WargaHubApp
 private fun tag(t:String)=rule.onNodeWithTag(t)
 private fun txt(t:String)=rule.onNodeWithText(t)
 private fun wait(t:String) {
   rule.waitUntil(20000) {rule.onAllNodesWithTag(t).fetchSemanticsNodes().isNotEmpty()}
   idle()
 }
 private fun idle() {rule.mainClock.advanceTimeBy(650); rule.waitForIdle()}
 private fun click(n:SemanticsNodeInteraction) { n.assertIsEnabled().performSemanticsAction(SemanticsActions.OnClick); idle() }
 private fun hit(t:String) { click(tag(t)) }
 private fun snap(name:String){
   idle()
   Thread.sleep(350)
   val bm=inst.uiAutomation.takeScreenshot()
   File(app.filesDir,name+".png").outputStream().use {bm.compress(Bitmap.CompressFormat.PNG,100,it)}
   bm.recycle()
   println("Captured "+name)
 }
 private fun login(who:String){
   wait("welcome");hit("mulai");wait("email")
   tag("email").performTextReplacement(who+"@zaini.local")
   tag("password").performTextReplacement("Zaini#062026");hit("masuk");wait("home_title")
 }
 private fun out(){
   hit("nav_account");wait("account_title");hit("keluar");hit("keluar_konfirmasi");wait("welcome")
 }
 private fun list(){
   hit("nav_reports");wait("reports_title");idle()
 }
 private fun read()=runBlocking {app.reports.observe().first()}
 private fun saved(t:String){
   wait(t)
   rule.mainClock.advanceTimeBy(5200)
   idle()
 }
 private fun draft(title:String,loc:String,desc:String,cat:String="Jalan"){
   wait("judul")
   tag("judul").performTextReplacement(title)
   if (cat!="") hit("kategori_"+cat)
   tag("lokasi").performTextReplacement(loc)
   tag("deskripsi").performTextReplacement(desc)
   idle()
 }
 private fun back() { rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() };idle() }
 @Test fun start(){
   wait("welcome");snap("M01_depan");click(txt("Baca privasi aplikasi"));snap("M01_privasi");click(txt("Tutup"))
   hit("mulai");wait("email");snap("M02_login")
   tag("email").performTextReplacement("nadia@zaini.local")
   tag("password").performTextReplacement("salah-uji");hit("masuk");wait("login_error")
   tag("home_title").assertDoesNotExist();snap("M02_ditolak")
   tag("password").performTextReplacement("Zaini#062026");hit("masuk");wait("home_title")
   snap("M03_beranda")
   hit("nav_services");wait("services_title");snap("M04_layanan")
   click(rule.onAllNodesWithText("Buka panduan")[0]);snap("M04_panduan");click(txt("Tutup"))
   hit("nav_account");wait("account_title");snap("M04_akun")
   hit("nav_home");wait("home_title");list();wait("tambah")
   txt("Belum ada laporan").assertExists();snap("M05_kosong")
   hit("tambah");draft("Abcd","AB","1234567890123456789","");hit("simpan")
   txt("Judul 5–100 karakter.").assertExists();check(read().isEmpty());snap("M06_validasi")
   draft("P06-A-001","Gang Melati","Jalan berlubang di depan pos simulasi.")
   snap("M07_form");hit("simpan");saved("reports_title")
   hit("tambah");draft("P06-A-002","Blok Cempaka","Permukaan jalan retak dekat taman demo.")
   hit("simpan");saved("reports_title");check(read().size==2)
   snap("M07_dua")
 }
 @Test fun change(){
   login("nadia");list();wait("tambah")
   val one=read().first{it.title=="P06-A-001"}
   val two=read().first{it.title=="P06-A-002"}
   tag("search").performTextReplacement("Melati");click(rule.onAllNodesWithText("BARU")[0]);idle()
   txt("P06-A-002").assertDoesNotExist();snap("M08_filter")
   click(txt("Reset pencarian dan filter"));wait("report_"+one.id);snap("M08_reset")
   hit("report_"+one.id);wait("ubah");snap("M09_awal")
   hit("ubah");wait("judul");tag("judul").performTextReplacement("P06-A-001 revisi")
   hit("simpan");saved("detail_title")
   val updated=read().first{it.id==one.id}
   check(updated.title=="P06-A-001 revisi" && updated.createdAt==one.createdAt && read().size==2)
   println("ID "+updated.id+" createdAt "+updated.createdAt)
   snap("M09_ubah")
   back();wait("report_"+two.id);hit("report_"+two.id);wait("hapus")
   hit("hapus");snap("M10_dialog");click(txt("Batal"));check(read().size==2);snap("M10_batal")
   hit("hapus");hit("hapus_konfirmasi");saved("reports_title");check(read().single().id==one.id);snap("M11_hapus")
 }
 @Test fun roles(){
   login("raka");list();wait("tambah");check(read().isEmpty());snap("M12_kosong")
   hit("tambah");draft("P06-B-001","Taman Biru","Sampah plastik di sekitar taman demo.","Sampah")
   hit("simpan");saved("reports_title");check(read().single().title=="P06-B-001");snap("M12_raka")
   out();login("petugas");list();check(read().size==2);snap("M13_petugas")
   val id=read().first{it.title=="P06-A-001 revisi"}.id
   hit("report_"+id);wait("status");snap("M14_baru")
   hit("status");rule.waitUntil(8000){rule.onAllNodesWithText("Status: DIPROSES").fetchSemanticsNodes().isNotEmpty()};snap("M14_proses")
   hit("status");rule.waitUntil(8000){rule.onAllNodesWithText("Status: SELESAI").fetchSemanticsNodes().isNotEmpty()}
   tag("status").assertDoesNotExist();snap("M14_selesai")
   back();out();login("nadia");list();hit("report_"+id);wait("detail_title")
   txt("Status: SELESAI").assertExists();tag("hapus").assertDoesNotExist();tag("ubah").assertDoesNotExist();snap("M15_nadia")
   back();out();snap("M16_keluar")
 }
}