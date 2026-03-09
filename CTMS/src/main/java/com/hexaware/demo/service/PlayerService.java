package com.hexaware.demo.service;

import java.util.List;

import com.hexaware.demo.dto.PlayerDTO;
import com.hexaware.demo.entity.Player;

public interface PlayerService {
	Player addPlayer(PlayerDTO dto);

    List<Player> getAllPlayers();

    Player getPlayerById(int id);

    Player updatePlayer(int playerId, PlayerDTO dto);

    void deletePlayer(int id);
}
