package dev.tiagoaguiar.kingburguer.core.validation

import dev.tiagoaguiar.kingburguer.R


class ConfirmPasswordValidator {

    fun validate(password: String, confirmPassword: String): TextString? {
        if (confirmPassword.isBlank()) {
            return ResourceString(R.string.error_confirm_password_blank)
        }

        if (password.isNotBlank() && confirmPassword != password) {
            return ResourceString(R.string.error_confirm_password_invalid)
        }

        return null
    }

}