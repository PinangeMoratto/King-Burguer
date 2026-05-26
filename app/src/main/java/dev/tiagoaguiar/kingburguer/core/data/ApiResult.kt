package dev.tiagoaguiar.kingburguer.core.data

//Classe selada para tratamento de respostas da API
sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String): ApiResult<Nothing>()
}

//Classe para tratamento detalhado de erros da API
data class ErrorDetail(val message: String)

//Classe para tratamento de erros de autenticação
data class ErrorAuth(val detail: ErrorDetail)

//Classe para tratamento de erros genéricos
data class Error(val detail: String)