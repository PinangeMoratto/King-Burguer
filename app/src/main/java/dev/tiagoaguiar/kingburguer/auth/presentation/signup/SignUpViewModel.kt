package dev.tiagoaguiar.kingburguer.auth.presentation.signup

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.tiagoaguiar.kingburguer.auth.data.UserCreateRequest
import dev.tiagoaguiar.kingburguer.auth.domain.AuthRepository
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.core.validation.BirthdayValidator
import dev.tiagoaguiar.kingburguer.core.validation.ConfirmPasswordValidator
import dev.tiagoaguiar.kingburguer.core.validation.DocumentValidator
import dev.tiagoaguiar.kingburguer.core.validation.EmailValidator
import dev.tiagoaguiar.kingburguer.core.validation.NameValidator
import dev.tiagoaguiar.kingburguer.core.validation.PasswordValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    var formState by mutableStateOf(FormState())

    private val emailValidator = EmailValidator()
    private val nameValidator = NameValidator()
    private val passwordValidator = PasswordValidator()
    private val confirmPasswordValidator = ConfirmPasswordValidator()
    private val documentValidator = DocumentValidator()
    private val birthdayValidator = BirthdayValidator()

    fun reset() {
        _uiState.update { SignUpUiState() }
    }

    fun updateEmail(newEmail: String) {
        val textString = emailValidator.validate(newEmail)
        formState = formState.copy(
            email = FieldState(field = newEmail, error = textString, isValid = textString == null)
        )
        updateButton()
    }

    fun updateName(newName: String) {
        val textString = nameValidator.validate(newName)
        formState = formState.copy(
            name = FieldState(field = newName, error = textString, isValid = textString == null)
        )
        updateButton()
    }

    fun updatePassword(newPassword: String) {
        var textString = passwordValidator.validate(formState.confirmPassword.field, newPassword)
        formState = formState.copy(
            password = FieldState(
                field = newPassword,
                error = textString,
                isValid = textString == null
            )
        )
        textString = confirmPasswordValidator.validate(newPassword, formState.confirmPassword.field)
        formState = formState.copy(
            confirmPassword = FieldState(
                field = formState.confirmPassword.field,
                error = textString,
                isValid = textString == null
            )
        )

        updateButton()
    }

    fun updatePasswordConfirm(confirmPassword: String) {
        var textString =
            confirmPasswordValidator.validate(formState.password.field, confirmPassword)
        formState = formState.copy(
            confirmPassword = FieldState(
                field = confirmPassword,
                error = textString,
                isValid = textString == null
            )
        )
        textString = passwordValidator.validate(confirmPassword, formState.password.field)
        formState = formState.copy(
            password = FieldState(
                field = formState.password.field,
                error = textString,
                isValid = textString == null
            )
        )

        updateButton()
    }

    fun updateDocument(newDocument: String) {
        val textString = documentValidator.validate(formState.document.field, newDocument)
        formState = formState.copy(
            document = FieldState(
                field = documentValidator.result,
                error = textString,
                isValid = textString == null
            )
        )
        updateButton()
    }

    fun updateBirthday(newBirthday: String) {
        val textString = birthdayValidator.validate(formState.birthday.field, newBirthday)
        formState = formState.copy(
            birthday = FieldState(
                field = birthdayValidator.result,
                error = textString,
                isValid = textString == null
            )
        )
        updateButton()
    }

    private fun updateButton() {
        val formIsValid = with(formState) {
            email.isValid &&
                    name.isValid &&
                    password.isValid &&
                    confirmPassword.isValid &&
                    document.isValid &&
                    birthday.isValid
        }

        formState = formState.copy(
            formIsValid = formIsValid
        )
    }

    fun send() {
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            with(formState) {
                val date = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
                    .parse(birthday.field)

                val dateFormatted = java.text.SimpleDateFormat(
                    "yyyy-MM-dd",
                    java.util.Locale.getDefault()
                )
                    .format(date!!) // unwrap

                val documentFormatted = document.field.filter { it.isDigit() }

                val userCreateRequest = UserCreateRequest(
                    name = name.field,
                    email = email.field,
                    password = password.field,
                    document = documentFormatted,
                    birthday = dateFormatted,
                )

                val result = repository.postUser(userCreateRequest)
                Log.i("Teste", "result is $result")
                // grande poder da classe selada!
                // tratar nossas classes com WHEN

                when(result) {
                    is ApiResult.Success -> {
                        _uiState.update { it.copy(isLoading = false, goToLogin = true) }
                    }
                    is ApiResult.Error -> {
                        _uiState.update { it.copy(isLoading = false, error = result.message) }
                    }
                }
            }
        }
    }

}