package dev.tiagoaguiar.kingburguer.core.validation

import android.util.Patterns
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import dev.tiagoaguiar.kingburguer.R


interface TextString {
//    @Composable
//    fun asString(): String

    @get:Composable
    val value: String
}

class ResourceString(@StringRes private val input: Int): TextString {
    override val value: String
        @Composable
        get() = stringResource(input)

//    @Composable
//    override fun asString(): String {
//        return stringResource(input)
//    }
}

class RawString(private val input: String): TextString {
    override val value: String
        @Composable
        get() = input

//    @Composable
//    override fun asString(): String {
//        return input
//    }
}

class EmailValidator {

    fun validate(email: String): TextString? {
        if (email.isBlank()) {
            return ResourceString(R.string.error_email_blank)
        }

        if (!isEmailValid(email)) {
            return ResourceString(R.string.error_email_invalid)
        }

        return null
    }

    private fun isEmailValid(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}