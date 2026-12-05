import java.util.HashMap;
import java.util.Map;

public class PhoneBook {

    private final Map<String, Long> byName = new HashMap<>();
    private final Map<Long, String> byNumber = new HashMap<>();

    public int add(String name, long number) {
        byName.put(name, number);
        byNumber.put(number, name);
        return byName.size();
    }

    public String findByNumber(long number) {
        return byNumber.get(number);
    }

    public long findByName(String name) {
        return byName.get(name);
    }

    public String printAllNames(){
        return null;
    }
}
