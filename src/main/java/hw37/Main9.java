package hw37;

import java.util.ArrayList;

public class Main9 {
    public static void main(String[] args) {
        ArrayList<Employee> empolyess = new ArrayList<>();
        empolyess.add(new Employee(1, 2500.0));
        empolyess.add(new Employee(2, 250.0));
        empolyess.add(new Employee(3, 25.0));

        Employee employee = empolyess.get(0);
        double min = employee.getSalary();
        double max = employee.getSalary();
        for (Employee empoyes : empolyess) {
            System.out.println(empoyes);

            if ( min > empoyes.getSalary()) {
                min = empoyes.getSalary();
            }
            if ( max < empoyes.getSalary() ) {
                max = empoyes.getSalary();
            }
        }
        System.out.println(min);
        System.out.println(max);
    }

    public static class Employee {
        int id;
        double salary;

        public Employee(int id, double salary) {
            this.id = id;
            this.salary = salary;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "id=" + id +
                    ", salary=" + salary +
                    '}';
        }
    }
}

