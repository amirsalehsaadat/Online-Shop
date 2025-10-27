package com.Amir.onlineshop.repository

import com.Amir.onlineshop.data.local.DataStoreUtil
import com.Amir.onlineshop.data.local.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginRepository @Inject constructor(
    private val dsUtil: DataStoreUtil
) {

    companion object {
        const val USERNAME_KEY = "username"
        const val PASSWORD_KEY = "password"
    }

    suspend fun setUserData(user: User) {
        dsUtil.putString(USERNAME_KEY, user.userName)
        dsUtil.putString(PASSWORD_KEY, user.password)
    }

    suspend fun userDataValidation(user: User) =
        dsUtil.getString(USERNAME_KEY) == user.userName &&
                dsUtil.getString(PASSWORD_KEY) == user.password

    fun isLoggedIn(): Flow<Boolean> = dsUtil.isLoggedIn

    suspend fun setLoggedIn(value: Boolean){
        dsUtil.setLoggedIn(value)
    }
}