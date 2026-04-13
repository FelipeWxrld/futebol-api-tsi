
package com.example.footballapi;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Entity
public class Team {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@NotBlank
private String name;

@NotBlank
private String city;

@NotBlank
private String coach;

@OneToMany(mappedBy="team")
private List<Player> players;

public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public String getCity(){return city;}
public void setCity(String city){this.city=city;}
public String getCoach(){return coach;}
public void setCoach(String coach){this.coach=coach;}
}
