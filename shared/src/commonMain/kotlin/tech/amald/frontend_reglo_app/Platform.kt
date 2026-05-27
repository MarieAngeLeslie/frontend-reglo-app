package tech.amald.frontend_reglo_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform