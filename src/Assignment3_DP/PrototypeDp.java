package Assignment3_DP;

import java.util.ArrayList;
import java.util.List;

public class PrototypeDp {

    public static void main(String[] args) {
        Employee harshit = new Employee("harshit", 12, List.of("mes","ins"));
        System.out.println(harshit.toString());

        Employee om = harshit.clone1();
        om.projectList.add("asd");
        System.out.println(om.toString());

    }
}

class Employee{
    String name;
    int salary;
    List<String> projectList;

    public Employee(String name, int salary, List<String> projectList) {
        this.name = name;
        this.salary = salary;
        this.projectList = projectList.isEmpty() ? new ArrayList<>() : projectList;
    }

    Employee clone1(){
        return new Employee(this.name,this.salary, new ArrayList<>(this.projectList));

    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", projectList=" + projectList +
                '}';
    }
}


