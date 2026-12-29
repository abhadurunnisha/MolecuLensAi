package com.example.moleculensai.utils

import android.util.Patterns
import java.security.MessageDigest

object Validators {

    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun isValidSmiles(smiles: String): Boolean {
        val trimmed = smiles.trim()
        if (trimmed.length < 2) return false
        val allowedRegex = Regex("^[A-Za-z0-9@+\\-\\[\\]()=#$:/\\\\.%]+$")
        return allowedRegex.matches(trimmed)
    }

    fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
