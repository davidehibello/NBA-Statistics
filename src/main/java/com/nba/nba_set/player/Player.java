package com.nba.nba_set.player;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  //Indicates that the class is a JPA Entity; means that the class will be mapped to a table in the database
@Table(name="player_stats") //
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

    public Player() {

    }

    public Player(
            Integer player_id, String name, Integer rank, Integer team_id, String team,
            Integer GP, Integer MIN, Integer FGM, Integer FGA, Double FG_PCT,
            Integer FG3M, Integer FG3A, Double FG3_PCT, Integer FTM, Integer FTA,
            Double FT_PCT, Integer OREB, Integer DREB, Integer REB, Integer AST,
            Integer STL, Integer BLK, Integer TOV, Integer PF, Integer PTS,
            Integer EFF, Double AST_TOV, Double STL_TOV) {
        this.player_id = player_id;
        this.name = name;
        this.rank = rank;
        this.team_id = team_id;
        this.team = team;
        this.GP = GP;
        this.MIN = MIN;
        this.FGM = FGM;
        this.FGA = FGA;
        this.FG_PCT = FG_PCT;
        this.FG3M = FG3M;
        this.FG3A = FG3A;
        this.FG3_PCT = FG3_PCT;
        this.FTM = FTM;
        this.FTA = FTA;
        this.FT_PCT = FT_PCT;
        this.OREB = OREB;
        this.DREB = DREB;
        this.REB = REB;
        this.AST = AST;
        this.STL = STL;
        this.BLK = BLK;
        this.TOV = TOV;
        this.PF = PF;
        this.PTS = PTS;
        this.EFF = EFF;
        this.AST_TOV = AST_TOV;
        this.STL_TOV = STL_TOV;
    }

    public Player(String name) {
        this.name = name;
    }

    public Integer getPlayer_id() {
        return player_id;
    }

    public void setPlayer_id(Integer player_id) {
        this.player_id = player_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Integer getGP() {
        return GP;
    }

    public void setGP(Integer GP) {
        this.GP = GP;
    }

    public Integer getMIN() {
        return MIN;
    }

    public void setMIN(Integer MIN) {
        this.MIN = MIN;
    }

    public Integer getFGM() {
        return FGM;
    }

    public void setFGM(Integer FGM) {
        this.FGM = FGM;
    }

    public Integer getFGA() {
        return FGA;
    }

    public void setFGA(Integer FGA) {
        this.FGA = FGA;
    }

    public Double getFG_PCT() {
        return FG_PCT;
    }

    public void setFG_PCT(Double FG_PCT) {
        this.FG_PCT = FG_PCT;
    }

    public Integer getFG3M() {
        return FG3M;
    }

    public void setFG3M(Integer FG3M) {
        this.FG3M = FG3M;
    }

    public Integer getFG3A() {
        return FG3A;
    }

    public void setFG3A(Integer FG3A) {
        this.FG3A = FG3A;
    }

    public Double getFG3_PCT() {
        return FG3_PCT;
    }

    public void setFG3_PCT(Double FG3_PCT) {
        this.FG3_PCT = FG3_PCT;
    }

    public Integer getFTM() {
        return FTM;
    }

    public void setFTM(Integer FTM) {
        this.FTM = FTM;
    }

    public Integer getFTA() {
        return FTA;
    }

    public void setFTA(Integer FTA) {
        this.FTA = FTA;
    }

    public Double getFT_PCT() {
        return FT_PCT;
    }

    public void setFT_PCT(Double FT_PCT) {
        this.FT_PCT = FT_PCT;
    }

    public Integer getOREB() {
        return OREB;
    }

    public void setOREB(Integer OREB) {
        this.OREB = OREB;
    }

    public Integer getDREB() {
        return DREB;
    }

    public void setDREB(Integer DREB) {
        this.DREB = DREB;
    }

    public Integer getREB() {
        return REB;
    }

    public void setREB(Integer REB) {
        this.REB = REB;
    }

    public Integer getAST() {
        return AST;
    }

    public void setAST(Integer AST) {
        this.AST = AST;
    }

    public Integer getSTL() {
        return STL;
    }

    public void setSTL(Integer STL) {
        this.STL = STL;
    }

    public Integer getBLK() {
        return BLK;
    }

    public void setBLK(Integer BLK) {
        this.BLK = BLK;
    }

    public Integer getTOV() {
        return TOV;
    }

    public void setTOV(Integer TOV) {
        this.TOV = TOV;
    }

    public Integer getPF() {
        return PF;
    }

    public void setPF(Integer PF) {
        this.PF = PF;
    }

    public Integer getPTS() {
        return PTS;
    }

    public void setPTS(Integer PTS) {
        this.PTS = PTS;
    }

    public Integer getEFF() {
        return EFF;
    }

    public void setEFF(Integer EFF) {
        this.EFF = EFF;
    }

    public Double getAST_TOV() {
        return AST_TOV;
    }

    public void setAST_TOV(Double AST_TOV) {
        this.AST_TOV = AST_TOV;
    }

    public Double getSTL_TOV() {
        return STL_TOV;
    }

    public void setSTL_TOV(Double STL_TOV) {
        this.STL_TOV = STL_TOV;
    }


}
