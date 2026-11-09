package com.example.rasoi.util

/** Small helpers for turning a stored tutorial URL into embeddable UI data. */
object YoutubeUrls {

    private val VIDEO_ID_PATTERN = Regex(
        """(?:youtube\.com/(?:watch\?(?:.*&)?v=|embed/|shorts/|live/)|youtu\.be/)([A-Za-z0-9_-]{11})""",
    )

    /** Returns the 11-character video id, or null for search URLs / malformed links. */
    fun videoId(url: String?): String? {
        if (url.isNullOrBlank()) return null
        return VIDEO_ID_PATTERN.find(url)?.groupValues?.getOrNull(1)
    }

    fun thumbnailUrl(videoId: String): String =
        "https://img.youtube.com/vi/$videoId/hqdefault.jpg"
}
