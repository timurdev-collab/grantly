package com.grantly.android

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AdvisorDirectorySearchTest {
    private val advisor = AdvisorDirectoryItem(
        id = "advisor-1", name = "Jane Doe", title = "Counselor",
        organization = "Example University", summary = "Admissions",
        bio = "First-generation student mentor", specialties = listOf("Scholarships"),
        countries = listOf("Canada"), languages = listOf("Kazakh"), featured = false
    )

    @Test fun searchesAllPublicProfileFields() {
        listOf("Jane", "Counselor", "University", "Admissions", "first-generation",
            "Scholarships", "Canada", "Kazakh").forEach {
            assertTrue("Expected match for $it", advisor.matchesSearch(it))
        }
    }

    @Test fun ignoresCaseAndOuterWhitespace() {
        assertTrue(advisor.matchesSearch("  kAZaKH  "))
    }

    @Test fun blankQueryMatchesAndUnrelatedQueryDoesNot() {
        assertTrue(advisor.matchesSearch(""))
        assertTrue(advisor.matchesSearch("   "))
        assertFalse(advisor.matchesSearch("unrelated"))
        assertFalse(advisor.matchesSearch("advisor-1"))
    }
}
