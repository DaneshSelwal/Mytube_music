package com.mark1.mytubemusic.viewmodel

// Match split(" - ") even when adjacent separators share a space.
internal fun String.lastArtistSeparator(): Int {
    var last = -1
    var next = indexOf(" - ")
    while (next >= 0) {
        last = next
        next = indexOf(" - ", last + 3)
    }
    return last
}
