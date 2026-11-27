package com.qazaqtour.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element
import java.io.File
import java.util.regex.Pattern
import javax.xml.parsers.DocumentBuilderFactory

class StringResourcesParityTest {

    private fun findResFile(subPath: String): File {
        val candidates = listOf(
            File(subPath),
            File("app", subPath),
            File("../app", subPath)
        )
        return candidates.firstOrNull { it.exists() }
            ?: throw IllegalStateException("Resource file not found: $subPath in $candidates")
    }

    private data class ParsedStrings(
        val stringMap: Map<String, String>,
        val pluralsMap: Map<String, Map<String, String>>,
        val arrayMap: Map<String, List<String>>
    )

    private fun parseFile(file: File): ParsedStrings {
        val db = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        val doc = db.parse(file)
        doc.documentElement.normalize()

        val stringMap = mutableMapOf<String, String>()
        val strings = doc.getElementsByTagName("string")
        for (i in 0 until strings.length) {
            val el = strings.item(i) as Element
            val name = el.getAttribute("name")
            val text = el.textContent
            stringMap[name] = text
        }

        val pluralsMap = mutableMapOf<String, Map<String, String>>()
        val plurals = doc.getElementsByTagName("plurals")
        for (i in 0 until plurals.length) {
            val el = plurals.item(i) as Element
            val name = el.getAttribute("name")
            val items = el.getElementsByTagName("item")
            val itemsMap = mutableMapOf<String, String>()
            for (j in 0 until items.length) {
                val item = items.item(j) as Element
                itemsMap[item.getAttribute("quantity")] = item.textContent
            }
            pluralsMap[name] = itemsMap
        }

        val arrayMap = mutableMapOf<String, List<String>>()
        val arrays = doc.getElementsByTagName("string-array")
        for (i in 0 until arrays.length) {
            val el = arrays.item(i) as Element
            val name = el.getAttribute("name")
            val items = el.getElementsByTagName("item")
            val itemList = mutableListOf<String>()
            for (j in 0 until items.length) {
                val item = items.item(j) as Element
                itemList.add(item.textContent)
            }
            arrayMap[name] = itemList
        }

        return ParsedStrings(stringMap, pluralsMap, arrayMap)
    }

    private val formatPattern = Pattern.compile("%(\\d+\\$)?[-#+ 0,(<]?[0-9]*(\\.[0-9]+)?([a-zA-Z%])")

    private fun extractSpecifiers(text: String): List<String> {
        val matcher = formatPattern.matcher(text)
        val list = mutableListOf<String>()
        while (matcher.find()) {
            list.add(matcher.group())
        }
        return list.sorted()
    }

    @Test
    fun `all three languages have identical string, plurals and string-array keys`() {
        val ruFile = findResFile("src/main/res/values/strings.xml")
        val kkFile = findResFile("src/main/res/values-kk/strings.xml")
        val enFile = findResFile("src/main/res/values-en/strings.xml")

        val ru = parseFile(ruFile)
        val kk = parseFile(kkFile)
        val en = parseFile(enFile)

        assertEquals("String keys in RU and KK must match", ru.stringMap.keys, kk.stringMap.keys)
        assertEquals("String keys in RU and EN must match", ru.stringMap.keys, en.stringMap.keys)

        assertEquals("Plurals keys in RU and KK must match", ru.pluralsMap.keys, kk.pluralsMap.keys)
        assertEquals("Plurals keys in RU and EN must match", ru.pluralsMap.keys, en.pluralsMap.keys)

        assertEquals("Array keys in RU and KK must match", ru.arrayMap.keys, kk.arrayMap.keys)
        assertEquals("Array keys in RU and EN must match", ru.arrayMap.keys, en.arrayMap.keys)
    }

    @Test
    fun `format specifiers match across all languages for every key`() {
        val ru = parseFile(findResFile("src/main/res/values/strings.xml"))
        val kk = parseFile(findResFile("src/main/res/values-kk/strings.xml"))
        val en = parseFile(findResFile("src/main/res/values-en/strings.xml"))

        ru.stringMap.forEach { (key, ruVal) ->
            val ruSpecs = extractSpecifiers(ruVal)
            val kkSpecs = extractSpecifiers(kk.stringMap[key]!!)
            val enSpecs = extractSpecifiers(en.stringMap[key]!!)

            assertEquals("Format specifiers for string '$key' in RU and KK must match", ruSpecs, kkSpecs)
            assertEquals("Format specifiers for string '$key' in RU and EN must match", ruSpecs, enSpecs)
        }
    }

    @Test
    fun `plurals contain required quantities and no empty values`() {
        val ru = parseFile(findResFile("src/main/res/values/strings.xml"))
        val kk = parseFile(findResFile("src/main/res/values-kk/strings.xml"))
        val en = parseFile(findResFile("src/main/res/values-en/strings.xml"))

        ru.pluralsMap.forEach { (name, quantities) ->
            assertTrue("RU plurals '$name' must contain 'one'", quantities.containsKey("one"))
            assertTrue("RU plurals '$name' must contain 'few'", quantities.containsKey("few"))
            assertTrue("RU plurals '$name' must contain 'many'", quantities.containsKey("many"))
            assertTrue("RU plurals '$name' must contain 'other'", quantities.containsKey("other"))
            quantities.values.forEach { assertFalse("Empty quantity in RU plurals '$name'", it.isBlank()) }
        }

        kk.pluralsMap.forEach { (name, quantities) ->
            assertTrue("KK plurals '$name' must contain 'one'", quantities.containsKey("one"))
            assertTrue("KK plurals '$name' must contain 'other'", quantities.containsKey("other"))
            quantities.values.forEach { assertFalse("Empty quantity in KK plurals '$name'", it.isBlank()) }
        }

        en.pluralsMap.forEach { (name, quantities) ->
            assertTrue("EN plurals '$name' must contain 'one'", quantities.containsKey("one"))
            assertTrue("EN plurals '$name' must contain 'other'", quantities.containsKey("other"))
            quantities.values.forEach { assertFalse("Empty quantity in EN plurals '$name'", it.isBlank()) }
        }

        ru.stringMap.forEach { (k, v) -> assertFalse("Empty RU string '$k'", v.isBlank()) }
        kk.stringMap.forEach { (k, v) -> assertFalse("Empty KK string '$k'", v.isBlank()) }
        en.stringMap.forEach { (k, v) -> assertFalse("Empty EN string '$k'", v.isBlank()) }
    }
}
