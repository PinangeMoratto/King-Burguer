package dev.tiagoaguiar.kingburguer.core.validation

import dev.tiagoaguiar.kingburguer.R


class PasswordValidator {

    fun validate(password: String): TextString? {
        if (password.isBlank()) {
            return ResourceString(R.string.error_password_blank)
        }

        if (password.length < 8) {
            return ResourceString(R.string.error_password_invalid)
        }

        return null
    }

    fun validate(confirmPassword: String, password: String): TextString? {
        if (password.isBlank()) {
            return ResourceString(R.string.error_password_blank)
        }

        if (password.length < 8) {
            return ResourceString(R.string.error_password_invalid)
        }

        if (confirmPassword.isNotBlank() && confirmPassword != password) {
            return ResourceString(R.string.error_confirm_password_invalid)
        }

        return null
    }

}