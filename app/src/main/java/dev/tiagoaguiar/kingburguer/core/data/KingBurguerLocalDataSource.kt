package dev.tiagoaguiar.kingburguer.core.data

class KingBurguerLocalDataSource(
    private val localStorage: KingBurguerLocalStorage
) {
    // IN MEMORY
    // DATA STORE (persistence)
    private var userSession: UserCredentials? = null

    suspend fun fetchInitialUserCredentials(): UserCredentials {
       return userSession ?: localStorage.fetchInitialUserCredentials()
    }

    suspend fun updateUserCredential(userCredentials: UserCredentials, isPermanent: Boolean) {
        if (isPermanent) {
            localStorage.updateUserCredential(userCredentials)
        } else {
           userSession = userCredentials
        }
    }

}