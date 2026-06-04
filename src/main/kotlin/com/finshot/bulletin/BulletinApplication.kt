package com.finshot.bulletin

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BulletinApplication

fun main(args: Array<String>) {
	runApplication<BulletinApplication>(*args)
}
