package com.nba.nba_set.player;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  //Indicates that the class is a JPA Entity; means that the class will be mapped to a table in the database
@Table(name="player_statistics") //
public class Player {
    @Id  //sets this as our primary key
    @Column(name = "player_id", unique = true) //Tells springboot where to find this in our Postgres database
    private Integer player_id;
    private String player_name;
    private Integer rank;
    private Integer team_id;
    private String team;
    private Integer games_played;
    private Integer minutes_played;
    private Integer field_goals_made;
    private Integer field_goal_attempts;
    private Double field_goal_percentage;
    private Integer three_point_field_goal_made;
    private Integer three_point_field_goal_attempted;
    private Double three_point_field_goal_percentage;
    private Integer free_throws_made;
    private Integer free_throws_attempted;
    private Double free_throws_percentage;
    private Integer offensive_rebound;
    private Integer defensive_rebound;
    private Integer rebounds;
    private Integer assists;
    private Integer steals;
    private Integer blocks;
    private Integer turnovers;
    private Integer personal_fouls;
    private Integer points_scored;
    private Integer efficiency;
    private Double ast_tov_ratio;
    private Double stl_tov_ratio;

    public Player() {

    }

    public Player(
            Integer player_id, String player_name, Integer rank, Integer team_id, String team,
            Integer games_played, Integer minutes_played, Integer field_goals_made, Integer field_goal_attempts, Double field_goal_percentage,
            Integer three_point_field_goal_made, Integer three_point_field_goal_attempted, Double three_point_field_goal_percentage, Integer free_throws_made, Integer free_throws_attempted,
            Double free_throws_percentage, Integer offensive_rebound, Integer defensive_rebound, Integer rebounds, Integer assists,
            Integer steals, Integer blocks, Integer turnovers, Integer personal_fouls, Integer points_scored,
            Integer efficiency, Double ast_tov_ratio, Double stl_tov_ratio) {
        this.player_id = player_id;
        this.player_name = player_name;
        this.rank = rank;
        this.team_id = team_id;
        this.team = team;
        this.games_played = games_played;
        this.minutes_played = minutes_played;
        this.field_goals_made = field_goals_made;
        this.field_goal_attempts = field_goal_attempts;
        this.field_goal_percentage = field_goal_percentage;
        this.three_point_field_goal_made = three_point_field_goal_made;
        this.three_point_field_goal_attempted = three_point_field_goal_attempted;
        this.three_point_field_goal_percentage = three_point_field_goal_percentage;
        this.free_throws_made = free_throws_made;
        this.free_throws_attempted = free_throws_attempted;
        this.free_throws_percentage = free_throws_percentage;
        this.offensive_rebound = offensive_rebound;
        this.defensive_rebound = defensive_rebound;
        this.rebounds = rebounds;
        this.assists = assists;
        this.steals = steals;
        this.blocks = blocks;
        this.turnovers = turnovers;
        this.personal_fouls = personal_fouls;
        this.points_scored = points_scored;
        this.efficiency = efficiency;
        this.ast_tov_ratio = ast_tov_ratio;
        this.stl_tov_ratio = stl_tov_ratio;
    }

    public Player(String player_name) {
        this.player_name = player_name;
    }

    public Integer getPlayer_id() {
        return player_id;
    }

    public void setPlayer_id(Integer player_id) {
        this.player_id = player_id;
    }

    public String getName() {
        return player_name;
    }

    public void setName(String player_name) {
        this.player_name = player_name;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }

    public Integer getTeam_id() {
        return team_id;
    }

    public void setTeam_id(Integer team_id) {
        this.team_id = team_id;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public Integer getGames_played() {
        return games_played;
    }

    public void setGames_played(Integer games_played) {
        this.games_played = games_played;
    }

    public Integer getMinutes_played() {
        return minutes_played;
    }

    public void setMinutes_played(Integer minutes_played) {
        this.minutes_played = minutes_played;
    }

    public Integer getField_goals_made() {
        return field_goals_made;
    }

    public void setField_goals_made(Integer field_goals_made) {
        this.field_goals_made = field_goals_made;
    }

    public Integer getField_goal_attempts() {
        return field_goal_attempts;
    }

    public void setField_goal_attempts(Integer field_goal_attempts) {
        this.field_goal_attempts = field_goal_attempts;
    }

    public Double getField_goal_percentage() {
        return field_goal_percentage;
    }

    public void setField_goal_percentage(Double field_goal_percentage) {
        this.field_goal_percentage = field_goal_percentage;
    }

    public Integer getThree_point_field_goal_made() {
        return three_point_field_goal_made;
    }

    public void setThree_point_field_goal_made(Integer three_point_field_goal_made) {
        this.three_point_field_goal_made = three_point_field_goal_made;
    }

    public Integer getThree_point_field_goal_attempted() {
        return three_point_field_goal_attempted;
    }

    public void setThree_point_field_goal_attempted(Integer three_point_field_goal_attempted) {
        this.three_point_field_goal_attempted = three_point_field_goal_attempted;
    }

    public Double getThree_point_field_goal_percentage() {
        return three_point_field_goal_percentage;
    }

    public void setThree_point_field_goal_percentage(Double three_point_field_goal_percentage) {
        this.three_point_field_goal_percentage = three_point_field_goal_percentage;
    }

    public Integer getFree_throws_made() {
        return free_throws_made;
    }

    public void setFree_throws_made(Integer free_throws_made) {
        this.free_throws_made = free_throws_made;
    }

    public Integer getFree_throws_attempted() {
        return free_throws_attempted;
    }

    public void setFree_throws_attempted(Integer free_throws_attempted) {
        this.free_throws_attempted = free_throws_attempted;
    }

    public Double getFree_throws_percentage() {
        return free_throws_percentage;
    }

    public void setFree_throws_percentage(Double free_throws_percentage) {
        this.free_throws_percentage = free_throws_percentage;
    }

    public Integer getOffensive_rebound() {
        return offensive_rebound;
    }

    public void setOffensive_rebound(Integer offensive_rebound) {
        this.offensive_rebound = offensive_rebound;
    }

    public Integer getDefensive_rebound() {
        return defensive_rebound;
    }

    public void setDefensive_rebound(Integer defensive_rebound) {
        this.defensive_rebound = defensive_rebound;
    }

    public Integer getRebounds() {
        return rebounds;
    }

    public void setRebounds(Integer rebounds) {
        this.rebounds = rebounds;
    }

    public Integer getAssists() {
        return assists;
    }

    public void setAssists(Integer assists) {
        this.assists = assists;
    }

    public Integer getSteals() {
        return steals;
    }

    public void setSteals(Integer steals) {
        this.steals = steals;
    }

    public Integer getBlocks() {
        return blocks;
    }

    public void setBlocks(Integer blocks) {
        this.blocks = blocks;
    }

    public Integer getTurnovers() {
        return turnovers;
    }

    public void setTurnovers(Integer turnovers) {
        this.turnovers = turnovers;
    }

    public Integer getPersonal_fouls() {
        return personal_fouls;
    }

    public void setPersonal_fouls(Integer personal_fouls) {
        this.personal_fouls = personal_fouls;
    }

    public Integer getPoints_scored() {
        return points_scored;
    }

    public void setPoints_scored(Integer points_scored) {
        this.points_scored = points_scored;
    }

    public Integer getEfficiency() {
        return efficiency;
    }

    public void setEfficiency(Integer efficiency) {
        this.efficiency = efficiency;
    }

    public Double getAst_tov_ratio() {
        return ast_tov_ratio;
    }

    public void setAst_tov_ratio(Double ast_tov_ratio) {
        this.ast_tov_ratio = ast_tov_ratio;
    }

    public Double getStl_tov_ratio() {
        return stl_tov_ratio;
    }

    public void setStl_tov_ratio(Double stl_tov_ratio) {
        this.stl_tov_ratio = stl_tov_ratio;
    }


}
