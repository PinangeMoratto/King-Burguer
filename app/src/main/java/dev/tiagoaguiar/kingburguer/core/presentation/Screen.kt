package dev.tiagoaguiar.kingburguer.core.presentation

enum class Screen(val route: String) {
    LOGIN("login"),
    SIGNUP("signup"),
    MAIN("main"),

    // serão as rotas da tela principal
    HOME("home"),
    COUPON("coupon"),
    PROFILE("profile"),
    CLUBE("clube"),
    EXTRATO("extrato"),
    PRODUCT("product"),
}