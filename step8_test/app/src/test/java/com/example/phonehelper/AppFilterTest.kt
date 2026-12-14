package com.example.phonehelper

import org.junit.Assert.assertEquals
import org.junit.Test

class AppFilterTest {
    private val apps = listOf(
        AppItem("Settings", "a"), AppItem("Chrome", "b"), AppItem("Camera", "c"))

    @Test fun `빈 검색어면 전부`() {
        assertEquals(3, filterApps(apps, "  ").size)
    }

    @Test fun `대소문자는 무시`() {
        assertEquals(listOf("Settings"), filterApps(apps, "SET").map { it.label })
    }

    @Test fun `c로 찾으면 둘`() {
        assertEquals(listOf("Chrome", "Camera"), filterApps(apps, "c").map { it.label })
    }
}
