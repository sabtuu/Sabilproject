package com.sabilpangestu0079.sabilproject.navigation

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object About : Screen("about")
    object Result : Screen("result/{judul}/{isi}") {
        fun createRoute(judul: String, isi: String) = "result/$judul/$isi"
    }
}