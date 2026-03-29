package org.learn.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform