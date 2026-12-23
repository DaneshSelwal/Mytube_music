package com.mark1.mytubemusic.util

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import org.jsoup.Jsoup
import java.io.File
import java.net.URLEncoder

object ArtworkScraper {
    private val client = OkHttpClient.Builder().followSslRedirects(false).build()

    suspend fun fetchAndSaveAlbumArt(query: String, cacheDir: File, fileName: String): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val cachedFile = File(cacheDir, "$fileName.jpg")
                if (cachedFile.exists()) return@withContext true

                val encodedQuery = URLEncoder.encode("$query album art", "UTF-8")
                val url = "https://www.google.com/search?q=$encodedQuery&tbm=isch"

                val doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")
                    .get()

                val imageUrl = doc.select("img[data-src]").asSequence()
                    .mapNotNull { it.attr("data-src").toHttpUrlOrNull() }
                    .firstOrNull { it.isHttps } ?: return@withContext false

                val request = Request.Builder().url(imageUrl).build()
                client.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) return@withContext false
                    val body = response.body ?: return@withContext false
                    val temp = File.createTempFile("art", ".tmp", cacheDir)
                    try {
                        temp.outputStream().use { body.byteStream().copyTo(it) }
                        temp.renameTo(cachedFile)
                    } finally {
                        temp.delete()
                    }
                }
            } catch (_: java.io.IOException) {
                false
            }
        }
    }
}
