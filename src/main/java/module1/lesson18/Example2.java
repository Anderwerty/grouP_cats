package module1.lesson18;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Example2 {
    public static void main(String[] args) {
        HashMap<Key, Integer> map = new HashMap<>(1);
        map.put(new Key(1), 1);
        map.put(new Key(1), 2);

        Key key2 = new Key(2);
        map.put(key2, 2000);

        //key2.setValue(1000);
        System.out.println(map.get(key2));


        System.out.println(map.size());
        Set<Map.Entry<Key, Integer>> entries = map.entrySet();

        for (Map.Entry<Key, Integer> entry : entries) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

class Key {


    private final int value;

    public Key(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }


    @Override
    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (!(object instanceof Key)) {
            return false;
        }

        Key that = (Key) object;

        return that.value == this.value;
    }


    @Override
    public int hashCode() {
        return value;
    }
}
