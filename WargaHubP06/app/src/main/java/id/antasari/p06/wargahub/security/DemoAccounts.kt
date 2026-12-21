package id.antasari.p06.wargahub.security
import id.antasari.p06.wargahub.domain.Role
import id.antasari.p06.wargahub.domain.User
import java.security.MessageDigest
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
data class Account(val user: User, val salt: String, val verifier: String)
object DemoAccounts {
    val all = listOf(
        Account(User("warga-a", "Nadia", "nadia@zaini.local", Role.WARGA),
            "p06-zaini-a-2026",
            "ec4642413fa990ce0a8e9808d061a83aebc451df167367a5daacaa3f9770883b"),
        Account(User("warga-b", "Raka", "raka@zaini.local", Role.WARGA),
            "p06-zaini-b-2026",
            "7d342758aff0ab593b6b6bef6f295d22a576a5a4325a60a33ade80a83b6f06eb"),
        Account(User("petugas", "Petugas Demo", "petugas@zaini.local", Role.PETUGAS),
            "p06-zaini-c-2026",
            "26d8bbf4c873151142f019db77ae31895273c95ac2cfa860e1f4224364839594"),
    )
    fun verify(password: String, account: Account): Boolean {
        val chars = password.toCharArray()
        val spec = PBEKeySpec(chars, account.salt.toByteArray(Charsets.UTF_8), 120000, 256)
        return try {
            val actual = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).encoded
            val expected = account.verifier.chunked(2).map { it.toInt(16).toByte() }.toByteArray()
            MessageDigest.isEqual(actual, expected)
        } finally {
            chars.fill('\u0000')
            spec.clearPassword()
        }
    }
}
