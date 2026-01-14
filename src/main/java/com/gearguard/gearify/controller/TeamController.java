package com.gearguard.gearify.controller;

import com.gearguard.gearify.dto.team.TeamRequestDto;
import com.gearguard.gearify.dto.team.TeamResponseDto;
import com.gearguard.gearify.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping
    @PreAuthorize("hasAuthority('TEAM_CREATE')")
    public ResponseEntity<TeamResponseDto> createTeam(
            @RequestBody TeamRequestDto dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(teamService.createTeam(dto));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('TEAM_READ')")
    public ResponseEntity<List<TeamResponseDto>> getAllTeams() {
        return ResponseEntity.ok(teamService.getAllTeams());
    }

    @PostMapping("/{teamId}/users/{userId}")
    @PreAuthorize("hasAuthority('TEAM_UPDATE')")
    public ResponseEntity<Void> addUserToTeam(
            @PathVariable Long teamId,
            @PathVariable Long userId) {

        teamService.addUserToTeam(teamId, userId);
        return ResponseEntity.ok().build();
    }
}
