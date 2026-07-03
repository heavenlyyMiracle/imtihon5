package task3;

import com.github.javafaker.Faker;

import javax.annotation.processing.SupportedAnnotationTypes;
import java.util.*;
import java.util.stream.Collectors;

public class Main3 {
    public static void main(String[] args) {

        List<Employee> employees = generateEmp(500);


        /**
         * Har bitta posni yoshi va qarisi
         */
//        employees.stream().collect(Collectors.groupingBy(Employee::getPos))
//                .forEach((pos, list) -> {
//
//                    System.out.println(pos);
//                    List<Employee> emp = list.stream().sorted(Comparator.comparingInt(Employee::getAge)).toList();
//
//
//                    System.out.print(pos + " eng yosh ishchisi: " + emp.get(0));
//                    System.out.print(pos + " eng qari ishchisi: " + emp.get(emp.size() - 1));
//
//
//                });
//
//
//        employees.stream().collect(Collectors.groupingBy(Employee::getPos))
//                .forEach((pos, list) -> {
//                    System.out.print(pos + ": ");
//                    list.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).forEach(System.out::println);
//                });


        /**
         * Har bitta posni ishchilarini oyligi osish tartibida
         */
//        employees.stream().collect(Collectors.groupingBy(Employee::getPos))
//                .forEach((pos, list) -> {
//                    System.out.print("Position: "+pos);
//
//                    list.stream().sorted(Comparator.comparingDouble(Employee::getSalary))
//                            .forEach(System.out::print);
//
//                    System.out.println();
//
//                });


        /**
         * yoshi 40 otgan va eng kop oylik oladigan employeelar
         */
//        employees
//                .stream()
//                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
//                .filter(employee -> employee.getAge() >= 40)
//                .limit(3).forEach(System.out::println);


    }


    public static List<Employee> generateEmp(int n) {


        Faker faker = new Faker();

        List<Employee> employees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            Employee employee = new Employee();
            employee.setId(UUID.randomUUID().toString());
            employee.setName(faker.name().name());
            employee.setAge(new Random().nextInt(18, 50));
            employee.setPos(faker.job().position());
            employee.setSalary(new Random().nextDouble(1000, 5000));
            Gender gender = null;
            if (new Random().nextBoolean()) {
                gender = Gender.MALE;
            }
            else {
                gender = Gender.FEMALE;
            }
            employee.setGender(gender);
            employees.add(employee);
        }
        return employees;

    }
}
