package com.nba.nba_set.player;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository //Indicates that the repository is a spring data repository
public interface PlayerRepository extends JpaRepository<Player, Integer>{

    void deleteByName(String playerName);

    Optional<Player> findByName(String name);

}
