package dev.tiagoaguiar.kingburguer.common

import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import dev.tiagoaguiar.kingburguer.core.data.ApiResult
import dev.tiagoaguiar.kingburguer.core.data.Error
import dev.tiagoaguiar.kingburguer.core.data.ErrorAuth
import dev.tiagoaguiar.kingburguer.core.data.ErrorDetail
import retrofit2.Response

//Classe para tratar as respostas da API
suspend fun <T> apiCall(call: suspend () -> Response<T>): ApiResult<T> {
    try {
        val response = call()
        if (!response.isSuccessful) {
            val errorData = response.errorBody()?.string()?.let {  json ->
                if (response.code() == 401) { //Não autorizado
                    try {
                        val errorAuth = Gson().fromJson(json, ErrorAuth::class.java)
                        ApiResult.Error(errorAuth.detail.message)
                    } catch (e: JsonSyntaxException) {
                        val error = Gson().fromJson(json, Error::class.java)
                        ApiResult.Error(error.detail)
                    }
                } else {
                    try {
                        val err  = Gson().fromJson(json, Error::class.java)
                        ApiResult.Error(err.detail)
                    } catch (e: JsonSyntaxException) {
                        val err = Gson().fromJson(json, ErrorDetail::class.java)
                        ApiResult.Error(err.message)
                    }
                }
            }
            return errorData ?: ApiResult.Error("internal server error")
        }

        // Sucesso na requisição com API
        val data = response.body()

        if (data == null) {
            return ApiResult.Error("unexpected response success")
        }

        // Sucesso na requisição com API
        return ApiResult.Success(data)
    } catch (e: Exception) {
        return ApiResult.Error(e.message ?: "unexpected exception")
    }
}