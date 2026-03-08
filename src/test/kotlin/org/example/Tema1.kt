package org.example

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.select.Elements


data class RssItem(
    val title: String,
    val link: String,
    val description: String
)

data class RssFeed(
    val title: String,
    val link: String,
    val description: String,
    val pubDate: String,
    val items: List<RssItem>
)

fun main() {
    val url = "http://rss.cnn.com/rss/edition.rss"

    println("Se descarca si se proceseaza feed-ul RSS...")

    val doc: Document = Jsoup.connect(url).get()

    val channelTitle = doc.selectFirst("channel > title")?.text() ?: "Fara titlu"
    val channelLink = doc.selectFirst("channel > link")?.text() ?: "Fara link"
    val channelDesc = doc.selectFirst("channel > description")?.text() ?: "Fara descriere"
    val channelPubDate = doc.selectFirst("channel > pubDate")?.text() ?: "Fara data"

    val itemsList = mutableListOf<RssItem>()
    val itemElements: Elements = doc.select("channel > item")

    for (element in itemElements) {
        val itemTitle = element.selectFirst("title")?.text() ?: "Fara titlu"
        val itemLink = element.selectFirst("link")?.text() ?: "Fara link"
        val itemDesc = element.selectFirst("description")?.text() ?: "Fara descriere"

        itemsList.add(RssItem(itemTitle, itemLink, itemDesc))
    }

    val feed = RssFeed(channelTitle, channelLink, channelDesc, channelPubDate, itemsList)

    println("\n=== ${feed.title} ===")
    println("Publicat la: ${feed.pubDate}")
    println("-".repeat(50))

    for (item in feed.items) {
        println("Titlu: ${item.title}")
        println("Link:  ${item.link}")
        println("Description: ${item.description}")
        println("-".repeat(30))
    }
}