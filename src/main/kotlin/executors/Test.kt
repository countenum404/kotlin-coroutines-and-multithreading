package org.example.executors

import java.util.concurrent.Executors
import kotlin.concurrent.thread


data class Image(val id: Int)

fun processImage(image: Image) {
    println("Image $image is processing")
    Thread.sleep(1000)
    println("Image $image prcessed")
}

fun main() {
    val executorService = Executors.newCachedThreadPool()
    repeat(10_000) {
        executorService.execute {
            processImage(Image(it))
        }
    }
}