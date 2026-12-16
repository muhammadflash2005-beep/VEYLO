package com.veylo.controller

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyPairGenerator
import java.security.KeyStore
import java.security.MessageDigest
import java.security.interfaces.ECPublicKey
import java.security.spec.ECGenParameterSpec

/**
 * Stable device identity backed by Android Keystore.
 *
 * The EC private key is non-exportable and never leaves the device.
 * The public key can later be registered with the VEYLO control plane.
 */
data class LocalDeviceIdentity(
    val deviceId: String,
    val publicKeyBase64: String
)

object DeviceIdentity {
    private const val KEYSTORE = "AndroidKeyStore"
    private const val KEY_ALIAS = "com.veylo.controller.device.identity.v1"

    fun getOrCreate(context: Context): LocalDeviceIdentity {
        val keyStore = KeyStore.getInstance(KEYSTORE).apply { load(null) }
        if (!keyStore.containsAlias(KEY_ALIAS)) {
            val generator = KeyPairGenerator.getInstance(
                KeyProperties.KEY_ALGORITHM_EC,
                KEYSTORE
            )
            generator.initialize(
                KeyGenParameterSpec.Builder(
                    KEY_ALIAS,
                    KeyProperties.PURPOSE_SIGN or KeyProperties.PURPOSE_VERIFY
                )
                    .setAlgorithmParameterSpec(ECGenParameterSpec("secp256r1"))
                    .setDigests(KeyProperties.DIGEST_SHA256)
                    .setUserAuthenticationRequired(false)
                    .build()
            )
            generator.generateKeyPair()
        }

        val certificate = keyStore.getCertificate(KEY_ALIAS)
            ?: error("Android Keystore identity certificate is missing")
        val publicKey = certificate.publicKey as? ECPublicKey
            ?: error("Stored device identity is not an EC public key")
        val encoded = publicKey.encoded
        val digest = MessageDigest.getInstance("SHA-256").digest(encoded)
        val id = digest.joinToString("") { byte -> "%02x".format(byte) }
        return LocalDeviceIdentity(
            deviceId = id,
            publicKeyBase64 = Base64.encodeToString(encoded, Base64.NO_WRAP)
        )
    }
}
