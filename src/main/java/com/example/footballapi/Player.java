
package com.example.footballapi;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Player {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@NotBlank
private String name;

private int age;

@Enumerated(EnumType.STRING)
private Position position;

private int number;

@ManyToOne
private Team team;

public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public int getAge(){return age;}
public void setAge(int age){this.age=age;}
public Position getPosition(){return position;}
public void setPosition(Position position){this.position=position;}
public int getNumber(){return number;}
public void setNumber(int number){this.number=number;}
public Team getTeam(){return team;}
public void setTeam(Team team){this.team=team;}
}
