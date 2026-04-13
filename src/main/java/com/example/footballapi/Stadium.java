
package com.example.footballapi;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Stadium {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@NotBlank
private String name;

@NotBlank
private String city;

private int capacity;

private String type;

@OneToOne
private Team team;

public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public String getCity(){return city;}
public void setCity(String city){this.city=city;}
public int getCapacity(){return capacity;}
public void setCapacity(int capacity){this.capacity=capacity;}
public String getType(){return type;}
public void setType(String type){this.type=type;}
public Team getTeam(){return team;}
public void setTeam(Team team){this.team=team;}
}
