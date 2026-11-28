package com.nba.nba_set.player;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  //Indicates that the class is a JPA Entity; means that the class will be mapped to a table in the database
@Table (name="player_stats") //
public class Player {
    @Id  //sets this as our primary key
    @Column(name = "player_id", unique = true) //Tells springboot where to find this in our Postgres database
    private Integer player_id;
    private String name;
    private Integer rank;
    private Integer team_id;
    private String team;
    private Integer GP;
    private Integer MIN;
    private Integer FGM;
    private Integer FGA;
    private Double FG_PCT;
    private Integer FG3M;
    private Integer FG3A;
    private Double FG3_PCT;
    private Integer FTM;
    private Integer FTA;
    private Double FT_PCT;
    private Integer OREB;
    private Integer DREB;
    private Integer REB;
    private Integer AST;
    private Integer STL;
    private Integer BLK;
    private Integer TOV;
    private Integer PF;
    private Integer PTS;
    private Integer EFF;
    private Double AST_TOV;
    private Double STL_TOV;
}
