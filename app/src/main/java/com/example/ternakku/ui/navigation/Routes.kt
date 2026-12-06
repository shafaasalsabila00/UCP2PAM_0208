// Routes.kt
package com.example.ternakku.ui.navigation

object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val DETAIL = "detail/{id}"
    const val TAMBAH = "tambah"
    const val EDIT = "edit/{id}"

    fun detail(id: Int) = "detail/$id"
    fun edit(id: Int) = "edit/$id"
}