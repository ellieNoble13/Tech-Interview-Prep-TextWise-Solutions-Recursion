import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @org.junit.jupiter.api.Test
    void testRevString() {
        assertEquals("!yeH", Main.revString("Hey!"));
        assertEquals("olleh", Main.revString("hello"));
        assertEquals("a", Main.revString("a"));
        assertEquals("", Main.revString(""));
        assertEquals("racecar", Main.revString("racecar"));
    }


}