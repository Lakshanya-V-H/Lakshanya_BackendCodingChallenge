package com.hexaware.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.demo.dto.PlayerDTO;
import com.hexaware.demo.entity.Player;
import com.hexaware.demo.exception.PlayerNotFoundException;
import com.hexaware.demo.repository.PlayerRepository;

@Service
public class PlayerServiceImpl implements PlayerService{
	@Autowired
    private PlayerRepository repository;

    
    public Player addPlayer(PlayerDTO dto) {

        Player player = new Player();

        player.setPlayerName(dto.getPlayerName());
        player.setJerseyNumber(dto.getJerseyNumber());
        player.setRole(dto.getRole());
        player.setTotalMatches(dto.getTotalMatches());
        player.setTeamName(dto.getTeamName());
        player.setCountryState(dto.getCountryState());
        player.setDescription(dto.getDescription());

        return repository.save(player);
    }

   
    public List<Player> getAllPlayers() {
        return repository.findAll();
    }

 
    public Player getPlayerById(int id) {

        return repository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException());
    }

    
    public Player updatePlayer(int id, PlayerDTO dto) {

        Player player = getPlayerById(id);

        player.setPlayerName(dto.getPlayerName());
        player.setJerseyNumber(dto.getJerseyNumber());
        player.setRole(dto.getRole());
        player.setTotalMatches(dto.getTotalMatches());
        player.setTeamName(dto.getTeamName());
        player.setCountryState(dto.getCountryState());
        player.setDescription(dto.getDescription());

        return repository.save(player);
    }

    public void deletePlayer(int id) {

        Player player = getPlayerById(id);
        repository.delete(player);
    }	
}
