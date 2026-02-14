package model;


import lombok.*;

@NoArgsConstructor
@Setter
@Data
@ToString
@AllArgsConstructor


public class Student {
    private int id;
    private String name ;
    private String email;
    private String phone ;

}
