package module1.lesson18;

import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class Example3 {
    public static void main(String[] args) {
        Map<User, Integer> map = new TreeMap<>();
        map.put(new User("A"), 1);
        map.put(new User("B"), 2);
        map.put(new User("B"), 3);


        System.out.println(map.size());

        Comparator<User2> comparator = new Comparator<>() {
            @Override
            public int compare(User2 o1, User2 o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };

        Map<User2, Integer> map2 = new TreeMap<>(comparator);
        map2.put(new User2("A"), 1);
        map2.put(new User2("B"), 2);
        map2.put(new User2("B"), 3);


        System.out.println(map2.size());


    }
}

class User implements Comparable<User> {
    private final String name;


    User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }

        if (!(object instanceof User)) {
            return false;
        }

        User that = (User) object;

        return Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.name);
    }

    @Override
    public int compareTo(User that) {

        return this.name.compareTo(that.name);
    }
}

class User2 {
    private final String name;


    User2(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }

        if (!(object instanceof User2)) {
            return false;
        }

        User2 that = (User2) object;

        return Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.name);
    }

}
