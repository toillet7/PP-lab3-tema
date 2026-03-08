package org.example

import org.jsoup.Jsoup
import java.net.URL

class TreeNode(val url: String) {
    val children = mutableListOf<TreeNode>()

    override fun toString(): String {
        return url
    }
}

fun buildLinkTree(startUrl: String): TreeNode {
    val root = TreeNode(startUrl)
    val baseDomain = URL(startUrl).host
    val vizitate = mutableSetOf<String>()
    vizitate.add(startUrl)

    try {
        println("Extrag nivelul 1 pentru: ${startUrl} ...")
        val doc1 = Jsoup.connect(startUrl).get()
        val links1 = doc1.select("a[href]")

        for (link1 in links1) {
            val url1 = link1.absUrl("href")
            if (url1.isNotEmpty() && URL(url1).host == baseDomain && !vizitate.contains(url1)) {
                vizitate.add(url1)
                val node1 = TreeNode(url1)
                root.children.add(node1)

                try {
                    val doc2 = Jsoup.connect(url1).get()
                    val links2 = doc2.select("a[href]")

                    for (link2 in links2) {
                        val url2 = link2.absUrl("href")
                        if (url2.isNotEmpty() && URL(url2).host == baseDomain && !vizitate.contains(url2)) {
                            vizitate.add(url2)
                            node1.children.add(TreeNode(url2))
                        }
                    }
                } catch (e: Exception) {
                }
            }
        }
    } catch (e: Exception) {
        println("Eroare la accesarea site-ului principal.")
    }

    return root
}

fun serializeTree(node: TreeNode): String {
    val sb = StringBuilder()
    if (node.children.isNotEmpty()) {
        sb.append(node.url).append(": ")
        val copiiNume = node.children.map { it.url }
        sb.append(copiiNume.joinToString(", "))
        sb.append("\n")

        for (child in node.children) {
            val childSerialized = serializeTree(child)
            if (childSerialized.isNotBlank()) {
                sb.append(childSerialized)
            }
        }
    }
    return sb.toString()
}

fun deserializeTree(serializedData: String): TreeNode? {
    if (serializedData.isBlank()) return null

    val lines = serializedData.trim().split("\n")
    val noduriCreate = mutableMapOf<String, TreeNode>()
    var root: TreeNode? = null

    for (line in lines) {
        val parts = line.split(": ")
        if (parts.size == 2) {
            val parinteUrl = parts[0].trim()
            val copiiUrls = parts[1].split(",").map { it.trim() }

            val parinteNode = noduriCreate.getOrPut(parinteUrl) { TreeNode(parinteUrl) }

            if (root == null) {
                root = parinteNode
            }

            for (copilUrl in copiiUrls) {
                if (copilUrl.isNotEmpty()) {
                    val copilNode = noduriCreate.getOrPut(copilUrl) { TreeNode(copilUrl) }
                    parinteNode.children.add(copilNode)
                }
            }
        }
    }
    return root
}

fun main() {
    val urlStart = "https://stackoverflow.com/"

    println("=== 1. CONSTRUIRE ARBORE ===")
    val arbore = buildLinkTree(urlStart)

    println("\n=== 2. SERIALIZARE ===")
    val textSerializat = serializeTree(arbore)
    println(textSerializat)

    println("=== 3. DESERIALIZARE ===")
    val arboreRefacut = deserializeTree(textSerializat)
    if (arboreRefacut != null) {
        println("Arborele a fost refacut cu succes! Radacina este: ${arboreRefacut.url}")
        println("Numar de copii pe primul nivel: ${arboreRefacut.children.size}")
    } else {
        println("Nu s-a putut reface arborele.")
    }
}