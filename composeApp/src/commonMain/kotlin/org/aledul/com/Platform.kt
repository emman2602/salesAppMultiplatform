package org.aledul.com

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform