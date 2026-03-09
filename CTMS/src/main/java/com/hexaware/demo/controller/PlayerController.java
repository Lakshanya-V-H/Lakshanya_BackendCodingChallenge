package com.hexaware.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.demo.dto.PlayerDTO;
import com.hexaware.demo.service.PlayerService;
import com.hexaware.demo.entity.Player;

@RestController
@RequestMapping("api/players")
public class PlayerController {
	@Autowired
    private PlayerService service;

    @GetMapping("/getAll")
    public ResponseEntity<List<Player>> getAllPlayers() {

        return ResponseEntity.ok(service.getAllPlayers());
    }

    @GetMapping("getById/{playerId}")
    public ResponseEntity<Player> getbyId(@PathVariable int playerId) {

        return ResponseEntity.ok(service.getPlayerById(playerId));
    }

    @PostMapping("/addPlayer")
    public ResponseEntity<Player> addPlayer(@RequestBody PlayerDTO dto) {

        return ResponseEntity.ok(service.addPlayer(dto));
    }

    @PutMapping("updatePlayer/{playerId}")
    public ResponseEntity<Player> updatePlayer(@PathVariable int playerId,
                                               @RequestBody PlayerDTO dto) {

        return ResponseEntity.ok(service.updatePlayer(playerId, dto));
    }

    @DeleteMapping("deletePlayer/{playerId}")
    public ResponseEntity<String> deletePlayer(@PathVariable int playerId) {

        service.deletePlayer(playerId);
        return ResponseEntity.ok("Player deleted successfully");
    }
	
}
