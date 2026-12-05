import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PhoneBookTest {
    @Test
    public void add() {
        PhoneBook phoneBook = new PhoneBook();
        //given
        String name = "Petya";
        long number = 88_001_234_567L;
        int expected = 1;

        //when
        int actual = phoneBook.add(name, number);

        //then
        Assertions.assertEquals(expected, actual);
    }
}
