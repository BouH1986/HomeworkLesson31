public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Vasya", 88002345678L);
        int n = phoneBook.add("Petya", 88001234567L);
        System.out.println("Количество записей=" + n);
        String s = phoneBook.findByNumber(88001234567L);
        System.out.println("Имя по номеру=" + s);
        long l = phoneBook.findByName("Vasya");
        System.out.println("Номер по имени=" + l);
        System.out.println(phoneBook.printAllNames());
    }
}