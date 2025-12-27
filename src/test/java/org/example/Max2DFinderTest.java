package org.example;

import junit.framework.TestCase;
import org.junit.Test;

public class Max2DFinderTest extends TestCase {
    @Test
    public void testIntMatrix() {
        Integer[][] matrix = {
                {1,8, 3},
                {9,2, 7},
                {4,15, 6}
        };
        Integer max = Max2DFinder.findMax(matrix);
        assertEquals(Integer.valueOf(15), max);
    }
}