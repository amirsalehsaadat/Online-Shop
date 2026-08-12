package com.Amir.onlineshop.navigation

sealed class Screens(val route: String) {
    object Auth : Screens("auth")
    object Login: Screens("login")
    object Main: Screens("main")
    object Register: Screens("register")
    object Splash: Screens("splash")
    object ProfileMain: Screens("profileMain")
    object ProfileEdit: Screens("ProfileEdit")

    fun routeWithArgs(vararg args: String)=
        buildString {
            append(route)
            args.forEachIndexed{index , value ->
                append("?$index={$index}")
            }
        }

    fun paramsWithArgs(vararg args: String)=
        buildString {
            append(route)
            args.forEachIndexed {
                index , value ->
                append("?$index=$value")
            }
        }

    fun routeWithArgsMandatory(vararg arg: String)=
        buildString {
            append(route)
            arg.forEach {
                append("/{$it}")
            }
        }

    fun paramsWithArgsMandatory(vararg arg: String)=
        buildString {
            append(route)
            arg.forEach {
                append("/$it")
            }
        }







}
