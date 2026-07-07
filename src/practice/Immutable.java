package practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Immutable {

    private final int id;
    private final String name;
    private final List<String> empList;


    public Immutable(int id, String name, List<String> empList) {
        this.id = id;
        this.name = name;
        this.empList = empList == null              // for new Immutable(1, "John", null);
                ? List.of()
                : new ArrayList<>(empList);

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getEmpList() {
        return Collections.unmodifiableList(empList);
    }

//    Definition -> Immutable classes are used in production to ensure thread safety, avoid synchronization,
//    prevent accidental state changes, and make systems more reliable and predictable.
    //It helps to make class Threadsafe and remove use of synchronizaztion

//    Production rule of thumb 🧠 ->
    //    Make objects immutable by default.
    //    Make them mutable only when you must.

//    When NOT to use immutable classes ❌  ->
//        Production teams avoid immutability when:
//        Object is very large and frequently updated
//        Performance is extremely latency-sensitive
//        Object lifecycle is short and single-threaded
}
