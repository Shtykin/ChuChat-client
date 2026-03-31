package ru.shtykin.chuchatclient

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform