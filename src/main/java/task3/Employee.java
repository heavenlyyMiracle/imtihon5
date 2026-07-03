package task3;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {

    private String id;
    private String name;
    private int age;
    private String pos;
    private double salary;
    private Gender gender;

}
