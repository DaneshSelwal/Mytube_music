package com.mark1.mytubemusic.util

import java.io.File

data class LyricLine(
    val startTimeMs: Long,
    val text: String
)

object LrcParser {
    fun parse(lrcContent: String): List<LyricLine> {
        val lyrics = mutableListOf<LyricLine>()
        for (line in lrcContent.lineSequence()) {
            parseLine(line)?.let { lyrics.add(it) }
        }
        lyrics.sortBy { it.startTimeMs }
        return lyrics
    }

    private fun parseLine(line: String): LyricLine? {
        // Like Regex.find, skip arbitrary prefixes and stop at the first valid tag.
        var from = 0
        while (true) {
            val start = line.indexOf('[', from)
            if (start < 0 || line.length - start < 10) return null
            from = start + 1
            if (line[start + 3] != ':' || line[start + 6] != '.') continue
            val minutes = line.twoDigits(start + 1) ?: continue
            val seconds = line.twoDigits(start + 4) ?: continue
            val hundredths = line.twoDigits(start + 7) ?: continue
            var end = start + 9
            var millis = hundredths * 10
            if (line[end] != ']') {
                millis += line[end].digitToIntOrNull() ?: continue
                end++
                if (end >= line.length || line[end] != ']') continue
            }
            val text = line.substring(end + 1).trim()
            if (text.isEmpty()) return null
            return LyricLine(minutes * 60000L + seconds * 1000L + millis, text)
        }
    }

    private fun String.twoDigits(offset: Int): Int? {
        val tens = this[offset].digitToIntOrNull() ?: return null
        val ones = this[offset + 1].digitToIntOrNull() ?: return null
        return tens * 10 + ones
    }

    fun getLyricsFromFile(path: String): List<LyricLine> {
        val file = File(path)
        if (file.exists()) {
            return parse(file.readText())
        }
        return emptyList()
    }
}
