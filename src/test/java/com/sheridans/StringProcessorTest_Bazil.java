package com.sheridans;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class StringProcessorTest_Bazil {

    // Tests reversing a normal string
    @Test
    public void testReverseNormalCase_B() {
        StringProcessor processor = new StringProcessor();
        String result = processor.reverseText("hello");
        assertEquals("olleh", result, "Should reverse the string correctly");
    }

    // Test reverting null input
    @Test
    public void testReverseNullInput_B() {
        StringProcessor processor = new StringProcessor();
        String result = processor.reverseText(null);
        assertNull(result, "Should return null when input is null");
    }

    // Tests counting vowels in a string with mixed case vowels
    @Test
    public void testCountVowelsMixedCase_B() {
        StringProcessor processor = new StringProcessor();
        int result = processor.countVowels("ApplE");
        assertEquals(2, result, "Should count both uppercase and lowercase vowels");
    }

    // Tests counting vowels in a string with no vowels
    @Test
    public void testCountVowelsNoVowels_B() {
        StringProcessor processor = new StringProcessor();
        int result = processor.countVowels("rythem");
        assertEquals(0, result, "Should return 0 when there are no vowels");
    }

    // Additional test: reverse a palindrome string
    @Test
    public void testReversePalindrome_B() {
        StringProcessor processor = new StringProcessor();
        String result = processor.reverseText("madam");
        assertEquals("madam", result, "Should return the same string for a palindrome");
    }
}
