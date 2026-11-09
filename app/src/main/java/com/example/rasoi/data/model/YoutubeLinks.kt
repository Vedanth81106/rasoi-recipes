package com.example.rasoi.data.model

/**
 * Sample tutorial links.
 *
 * These deliberately point at YouTube search results so that no shipped sample
 * link 404s. Swap them for curated watch URLs when you build the real catalogue:
 * the detail screen extracts a video id and renders the real thumbnail whenever
 * the URL is a watch/shorts/youtu.be link. Any non-blank URL still gets a
 * "Watch tutorial" action, which is what the brief requires.
 */
object YoutubeLinks {
    const val MYSORE_MASALA_DOSA =
        "https://www.youtube.com/results?search_query=mysore+masala+dosa+recipe"
    const val DAVANAGERE_BENNE_DOSA =
        "https://www.youtube.com/results?search_query=davanagere+benne+dosa+recipe"
    const val PESARATTU =
        "https://www.youtube.com/results?search_query=pesarattu+recipe"
    const val HYDERABADI_DUM_BIRYANI =
        "https://www.youtube.com/results?search_query=hyderabadi+dum+biryani+recipe"
    const val CHETTINAD_CHICKEN =
        "https://www.youtube.com/results?search_query=chettinad+chicken+recipe"
}
