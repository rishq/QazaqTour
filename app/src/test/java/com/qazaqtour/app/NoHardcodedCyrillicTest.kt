package com.qazaqtour.app

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.util.regex.Pattern

class NoHardcodedCyrillicTest {

    private val allowlist = setOf(
        // Seed content is localized data, not UI copy: the Russian baseline lives here and the
        // per-language variants sit next to it, both consumed through the app language.
        "ReviewSeed.kt",
        "ReviewSeedI18n.kt"
    )

    private val cyrillicStringPattern = Pattern.compile("\"([^\"\\\\]*(\\\\.[^\"\\\\]*)*[\\u0400-\\u04FF]+[^\"\\\\]*(\\\\.[^\"\\\\]*)*)\"")

    private fun stripComments(content: String): String {
        // Strip block comments
        val blockCommentsPattern = Pattern.compile("/\\*.*?\\*/", Pattern.DOTALL)
        val withoutBlock = blockCommentsPattern.matcher(content).replaceAll("")
        // Strip line comments
        val lineCommentsPattern = Pattern.compile("//.*")
        return lineCommentsPattern.matcher(withoutBlock).replaceAll("")
    }

    private fun findMainJavaDir(): File {
        val candidates = listOf(
            File("src/main/java"),
            File("app/src/main/java"),
            File("../app/src/main/java")
        )
        return candidates.firstOrNull { it.exists() && it.isDirectory }
            ?: throw IllegalStateException("src/main/java directory not found in $candidates")
    }

    @Test
    fun `no hardcoded cyrillic string literals in main source set except allowlist`() {
        val root = findMainJavaDir()
        val violations = mutableListOf<String>()

        root.walkTopDown()
            .filter { it.isFile && it.extension == "kt" }
            .filter { it.name !in allowlist }
            .forEach { file ->
                val lines = file.readLines()
                var inBlockComment = false

                lines.forEachIndexed { index, rawLine ->
                    var line = rawLine.trim()
                    if (inBlockComment) {
                        if (line.contains("*/")) {
                            line = line.substringAfter("*/")
                            inBlockComment = false
                        } else {
                            return@forEachIndexed
                        }
                    }
                    if (line.contains("/*") && !line.contains("*/")) {
                        line = line.substringBefore("/*")
                        inBlockComment = true
                    } else if (line.contains("/*") && line.contains("*/")) {
                        line = stripComments(line)
                    }

                    if (line.contains("//")) {
                        line = line.substringBefore("//")
                    }

                    val matcher = cyrillicStringPattern.matcher(line)
                    while (matcher.find()) {
                        val match = matcher.group()
                        violations.add("${file.relativeTo(root).path}:${index + 1}: $match")
                    }
                }
            }

        assertTrue(
            "Found ${violations.size} hardcoded Cyrillic string literals:\n" + violations.joinToString("\n"),
            violations.isEmpty()
        )
    }
}
