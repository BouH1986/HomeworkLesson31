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

    @Test
    public void findByNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Petya", 88_001_234_567L);
        //given
        long number = 88_001_234_567L;
        String expected = "Petya";

        //when
        String actual = phoneBook.findByNumber(number);

        //then
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void findByName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Petya", 88_001_234_567L);
        //given
        String name = "Petya";
        long expected = 88_001_234_567L;

        //when
        long actual = phoneBook.findByName(name);

        //then
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void printAllNames() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Vasya", 88_002_345_678L);
        phoneBook.add("Petya", 88_001_234_567L);
        //given
        String expected = "[Petya, Vasya]";

        //when
        String actual = phoneBook.printAllNames();

        //then
        Assertions.assertEquals(expected, actual);
    }
}