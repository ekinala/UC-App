package com.ekinala.ucapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
