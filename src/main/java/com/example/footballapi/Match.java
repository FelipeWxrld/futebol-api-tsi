
package com.example.footballapi;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Match {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

private String homeTeam;
private String awayTeam;
private LocalDate date;
private String score;

public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getHomeTeam(){return homeTeam;}
public void setHomeTeam(String homeTeam){this.homeTeam=homeTeam;}
public String getAwayTeam(){return awayTeam;}
public void setAwayTeam(String awayTeam){this.awayTeam=awayTeam;}
public LocalDate getDate(){return date;}
public void setDate(LocalDate date){this.date=date;}
public String getScore(){return score;}
public void setScore(String score){this.score=score;}
}
