public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        int n = phoneBook.add("Petya", 88001234567L);
        System.out.println("kol-vo=" + n);
        String s = phoneBook.findByNumber(88001234567L);
        System.out.println(s);
    }
}
