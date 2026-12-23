package com.mark1.mytubemusic.util

import com.mark1.mytubemusic.viewmodel.lastArtistSeparator
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class LibraryTest {
    @get:Rule val files = TemporaryFolder()

    @Test fun timestampsSortStablyAcrossLineEndings() {
        val input = "[01:01.001] later\r\n[00:01.25] first \r[00:01.250] second\n[00:00.00]   "
        assertEquals(
            listOf(LyricLine(1250, "first"), LyricLine(1250, "second"), LyricLine(61001, "later")),
            LrcParser.parse(input)
        )
    }

    @Test fun firstValidTimestampWins() {
        val input = "prefix [ar:artist][xx:01.22][00:02.03][00:03.00] words"
        assertEquals(listOf(LyricLine(2030, "[00:03.00] words")), LrcParser.parse(input))
    }

    @Test fun malformedLinesAreIgnored() {
        for (tag in listOf("", "[0:01.22]", "[00:00.1]", "[00:00.1111]", "[00:00.01x]", "[00:00.12")) {
            assertEquals(emptyList<LyricLine>(), LrcParser.parse("$tag words"))
        }
        assertEquals(emptyList<LyricLine>(), LrcParser.parse("[00:00.123"))
    }

    @Test fun readsSidecarIfPresent() {
        val path = files.root.resolve("song.lrc")
        assertEquals(emptyList<LyricLine>(), LrcParser.getLyricsFromFile(path.path))
        path.writeText("[00:00.00] intro")
        assertEquals(listOf(LyricLine(0, "intro")), LrcParser.getLyricsFromFile(path.path))
    }

    @Test fun durationTruncatesFractionsAndKeepsTotalMinutes() {
        val previous = Locale.getDefault(Locale.Category.FORMAT)
        try {
            Locale.setDefault(Locale.Category.FORMAT, Locale.US)
            assertEquals("00:00", 0L.toFormattedDuration())
            assertEquals("00:59", 59999L.toFormattedDuration())
            assertEquals("01:00", 60000L.toFormattedDuration())
            assertEquals("61:05", 3665000L.toFormattedDuration())
            assertEquals("100:00", 6000000L.toFormattedDuration())
        } finally {
            Locale.setDefault(Locale.Category.FORMAT, previous)
        }
    }

    @Test fun filenameSplitKeepsEarlierSeparators() {
        for (name in listOf("simple", "A - B - Artist", "._Intro - - Singer", " - ", "Song - ")) {
            val parts = name.split(" - ")
            val expected = if (parts.size == 1) -1 else parts.dropLast(1).joinToString(" - ").length
            assertEquals(name, expected, name.lastArtistSeparator())
        }
    }
}
